#!/usr/bin/env python3
"""担当別の週次記録を検証し、ブラウザ用データと単体HTMLを生成する。標準ライブラリのみ。"""
import argparse
from datetime import date, timedelta
import json
from pathlib import Path
import sys

ROOT = Path(__file__).resolve().parents[1]
STATES = ['未確認', '未着手', '作業中', '確認待ち', '完了', 'ブロック']


def read(relative):
    return json.loads((ROOT / relative).read_text(encoding='utf-8'))


def load():
    plan, team = read('docs/weekly-plan.json'), read('planning/team.json')
    owners = [m['id'] for m in team['members']]
    if len(owners) != 3 or len(set(owners)) != 3:
        raise ValueError('担当者は重複のない3人で指定する')
    if plan['members'] != [m['name'] for m in team['members']]:
        raise ValueError('予定と担当者一覧が一致していない')
    weeks = {w['id']: w for w in plan['weeks']}
    if len(weeks) != len(plan['weeks']):
        raise ValueError('週IDが重複している')
    previous = None
    for w in weeks.values():
        start, end = date.fromisoformat(w['start']), date.fromisoformat(w['end'])
        if end < start or (end-start).days > 6 or len(w['tasks']) != 3:
            raise ValueError(f"{w['id']}: 期間または担当成果数が不正")
        if previous and start != previous + timedelta(days=1):
            raise ValueError('週の期間に重複または空白がある')
        previous = end
    all_tasks, records = {}, {}
    for member in team['members']:
        owner = member['id']
        if member['reviewer'] not in owners or member['reviewer'] == owner:
            raise ValueError(f'{owner}: 確認者は別のメンバーを指定する')
        source = read(f'planning/tasks/{owner}.json')
        if source['owner'] != owner:
            raise ValueError('ファイルと担当者が一致していない')
        tasks = source['tasks']
        if len(tasks) != len(weeks) or {t['weekId'] for t in tasks} != set(weeks):
            raise ValueError(f'{owner}: 各週に1件ずつ必要')
        for task in tasks:
            task_id = task['id']
            if task_id != task['weekId'] + '-' + owner or task_id in all_tasks:
                raise ValueError(f'{task_id}: IDが不正または重複')
            if task['status'] not in STATES:
                raise ValueError(f'{task_id}: 状態が不正')
            if len(task['steps']) < 3 or not all(isinstance(s,str) and s.strip() for s in task['steps']):
                raise ValueError(f'{task_id}: 具体的な手順を3件以上記載する')
            if not isinstance(task['evidence'], list) or not all(isinstance(e,str) and e.strip() for e in task['evidence']):
                raise ValueError(f'{task_id}: evidenceは空でない文字列の配列にする')
            for field in ['blocker','nextAction','handoff']:
                if not isinstance(task[field], str):
                    raise ValueError(f'{task_id}: {field}は文字列にする')
            for field in ['reviewedAt','updatedAt']:
                if task[field] is not None:
                    date.fromisoformat(task[field])
            if task['reviewedBy'] is not None and task['reviewedBy'] not in owners:
                raise ValueError(f'{task_id}: 確認者IDが不正')
            if task['status'] == '完了':
                if not task['evidence'] or task['reviewedBy'] not in owners or task['reviewedBy'] == owner or not task['reviewedAt']:
                    raise ValueError(f'{task_id}: 完了には証拠・別メンバーの確認者・確認日が必要')
            if task['status'] == 'ブロック' and (not task['blocker'].strip() or not task['nextAction'].strip()):
                raise ValueError(f'{task_id}: ブロックには理由と次の対応が必要')
            all_tasks[task_id] = task
        records[owner] = tasks
    for task in all_tasks.values():
        for dependency in task['dependencies']:
            if dependency['id'] not in all_tasks or dependency['kind'] not in ['start','integration']:
                raise ValueError(f"{task['id']}: 不明な依存先または依存区分")
            if task['status'] == '完了' and all_tasks[dependency['id']]['status'] != '完了':
                raise ValueError(f"{task['id']}: 完了前に依存先 {dependency['id']} の完了確認が必要")
    visited, visiting = set(), set()
    def visit(key):
        if key in visiting:
            raise ValueError(f'{key}: 依存が循環している')
        if key in visited:
            return
        visiting.add(key)
        for dep in all_tasks[key]['dependencies']:
            visit(dep['id'])
        visiting.remove(key)
        visited.add(key)
    for key in all_tasks:
        visit(key)
    return plan, team, records


def prompt(plan, team, member, task):
    week = next(w for w in plan['weeks'] if w['id'] == task['weekId'])
    spec = week['tasks'][team['members'].index(member)]
    reviewer = next(m['name'] for m in team['members'] if m['id'] == member['reviewer'])
    return '\n'.join([
        f"私は{member['name']}です。{team['repository']} の {task['id']} を進めてください。",
        'AGENTS.md（ClaudeはCLAUDE.mdも）、docs/ai-workflow.md、planning/team.json、docs/contracts.md、ゲーム・技術要件を読んでください。',
        f"対象：planning/tasks/{member['id']}.json の {task['id']}。週：{week['start']}〜{week['end']}（JST・仮日程）。",
        f"担当：{member['role']}。{member['boundary']}",
        f"今週の全体ゴール：{week['goal']}",
        f"今回の成果物：{spec['deliverable']}",
        '具体的な手順：',
        *[f'{i}. {step}' for i,step in enumerate(task['steps'],1)],
        f"完了条件：{spec['acceptance']}",
        '依存：' + (', '.join(d['id']+'（'+('結合前に確認' if d['kind']=='integration' else '着手前に確認')+'）' for d in task['dependencies']) or 'なし'),
        'まず最新の既定ブランチ、手元の変更、既存実装、依存タスクの記録を確認し、作業ブランチを用意してください。',
        f"ブランチ名の目安：work/{member['id']}/{week['id']}。既存ブランチに途中の作業があれば保護して継続してください。",
        '担当領域：' + '、'.join(member['paths']),
        '共有APIや他担当領域の変更は、先に変更案と影響を記録して関係者の合意を得てください。',
        '実装に応じた確認を行い、実行コマンド・環境・結果・未確認点を証拠として記録してください。',
        f"終わったら自分のタスクJSONのstatus・evidence・handoff・nextAction・updatedAtを更新し、python3 scripts/planning.py build --owner {member['id']} と python3 scripts/planning.py check を実行してください。",
        f"自分のブランチをpushして最新の既定ブランチ向けにPRを作成し、{reviewer}さんの確認待ちにしてください。人の確認前に完了扱い・自動マージをしないでください。",
        '授業の作業終了時は、タスクが途中でも docs/class-report.md に従い、当日の本人の実績から練習問題1の下書きを出してください。練習問題2は空欄で渡し、任意で本人が書くよう促してください。',
        'この授業ではゲームの開発を進める。政治制度の説明、まめちしき、カードやマスの細かいネタで判断に迷ったら、チームで一番詳しい久米に具体的な案と確認点を伝えて相談する。回答待ちの間も、仮データなどで独立して進められる実装・動作確認を続ける。その他、資料を読んでも解決しない不明点は作業を依頼した本人に相談する。',
        '着手前に不明点があれば既存資料から確認し、依存が未確定なら独立に進められる範囲を進めてください。'
    ])


def outputs(plan, team, records):
    schedule = {**plan, 'weeks': [{k:v for k,v in w.items() if k != 'tasks'} for w in plan['weeks']], 'team': team}
    def js(value):
        return json.dumps(value, ensure_ascii=False, indent=2).replace('<', '\\u003c')
    result = {'schedule.js': 'window.TEAM_PLAN = '+js(schedule)+';\n'}
    for member in team['members']:
        tasks=[]
        for task in records[member['id']]:
            w=next(w for w in plan['weeks'] if w['id']==task['weekId'])
            spec=w['tasks'][team['members'].index(member)]
            tasks.append({**task,**spec,'owner':member['id'],'prompt':prompt(plan,team,member,task)})
        result[member['id']+'.js']='window.TEAM_RECORDS = window.TEAM_RECORDS || {};\nwindow.TEAM_RECORDS['+json.dumps(member['id'])+'] = '+js(tasks)+';\n'
    return result


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    sub=parser.add_subparsers(dest='command',required=True)
    build=sub.add_parser('build');build.add_argument('--owner',choices=['kume','kaneko','fujishiro'])
    sub.add_parser('check')
    show=sub.add_parser('prompt');show.add_argument('task_id')
    export=sub.add_parser('export');export.add_argument('--output',required=True,type=Path)
    args=parser.parse_args()
    plan,team,records=load()
    generated=outputs(plan,team,records)
    directory=ROOT/'planning/generated'
    if args.command=='prompt':
        for member in team['members']:
            for task in records[member['id']]:
                if task['id']==args.task_id:
                    print(prompt(plan,team,member,task));return
        raise ValueError('対象タスクが見つかりません: '+args.task_id)
    if args.command=='build':
        directory.mkdir(parents=True,exist_ok=True)
        for name,content in generated.items():
            if args.owner and name != args.owner+'.js':
                continue
            (directory/name).write_text(content,encoding='utf-8')
        print('生成完了: '+(args.owner or '全員'))
    elif args.command=='check':
        for name,content in generated.items():
            if not (directory/name).exists() or (directory/name).read_text(encoding='utf-8') != content:
                raise ValueError(f'{name}が最新ではありません。担当分のbuildを実行してください')
        print(f"OK: {len(plan['weeks'])}週 / {sum(map(len,records.values()))}担当タスク / 記録・依存・生成物の整合")
    else:
        html=(ROOT/'docs/calendar.html').read_text(encoding='utf-8')
        html=html.replace('<link rel="stylesheet" href="../planning/calendar.css">','<style>\n'+(ROOT/'planning/calendar.css').read_text()+'\n</style>')
        for name,content in generated.items():
            html=html.replace(f'<script src="../planning/generated/{name}" defer></script>','<script>\n'+content+'\n</script>')
        html=html.replace('<script src="../planning/calendar.js" defer></script>','<script>\n'+(ROOT/'planning/calendar.js').read_text()+'\n</script>')
        # Inline scripts must run after their target DOM, just as defer scripts do in the repository version.
        start=html.index('<script>')
        end=html.rindex('</script>')+len('</script>')
        scripts=html[start:end]
        html=html[:start]+html[end:]
        html=html.replace('</body>',scripts+'\n</body>')
        args.output.parent.mkdir(parents=True,exist_ok=True)
        args.output.write_text(html,encoding='utf-8')
        print(str(args.output))


if __name__=='__main__':
    try:
        main()
    except (ValueError, KeyError, TypeError, OSError) as error:
        print('ERROR: '+str(error),file=sys.stderr)
        sys.exit(1)
