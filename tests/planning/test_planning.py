"""担当別の更新・依存・完了記録・単体HTMLの契約を検証する。"""
import contextlib
import importlib.util
import io
import json
from pathlib import Path
import shutil
import sys
import tempfile
import unittest
from unittest.mock import patch

REPO=Path(__file__).resolve().parents[2]
spec=importlib.util.spec_from_file_location('planning',REPO/'scripts/planning.py')
planning=importlib.util.module_from_spec(spec)
spec.loader.exec_module(planning)


class PlanningTest(unittest.TestCase):
    def setUp(self):
        self.temp=tempfile.TemporaryDirectory()
        self.root=Path(self.temp.name)
        (self.root/'docs').mkdir()
        shutil.copy(REPO/'docs/weekly-plan.json',self.root/'docs/weekly-plan.json')
        shutil.copytree(REPO/'planning',self.root/'planning')
        self.root_patch=patch.object(planning,'ROOT',self.root)
        self.root_patch.start()

    def tearDown(self):
        self.root_patch.stop()
        self.temp.cleanup()

    def edit(self,owner,callback):
        path=self.root/f'planning/tasks/{owner}.json'
        data=json.loads(path.read_text())
        callback(data['tasks'][0])
        path.write_text(json.dumps(data,ensure_ascii=False))

    def command(self,*args):
        with patch.object(sys,'argv',['planning.py',*args]),contextlib.redirect_stdout(io.StringIO()):
            planning.main()

    def test_three_people_have_each_week_and_specific_prompts(self):
        plan,team,records=planning.load()
        self.assertEqual(sum(map(len,records.values())),33)
        for member in team['members']:
            task=records[member['id']][0]
            prompt=planning.prompt(plan,team,member,task)
            self.assertIn(task['id'],prompt)
            self.assertIn(member['name'],prompt)
            self.assertIn('--owner '+member['id'],prompt)
            self.assertIn('人の確認前',prompt)

    def test_complete_needs_evidence_and_real_other_reviewer(self):
        self.edit('kume',lambda t:t.update(status='完了'))
        with self.assertRaisesRegex(ValueError,'完了には'):
            planning.load()

    def test_owner_cannot_review_own_completion(self):
        self.edit('kume',lambda t:t.update(status='完了',evidence=['実行結果'],reviewedBy='kume',reviewedAt='2026-12-04'))
        with self.assertRaisesRegex(ValueError,'完了には'):
            planning.load()

    def test_completion_waits_for_dependencies(self):
        self.edit('kaneko',lambda t:t.update(status='完了',evidence=['確認ログ'],reviewedBy='fujishiro',reviewedAt='2026-12-04'))
        with self.assertRaisesRegex(ValueError,'依存先'):
            planning.load()

    def test_dependency_cycles_are_rejected(self):
        self.edit('kume',lambda t:t.update(dependencies=[{'id':'w01-kaneko','kind':'integration'}]))
        with self.assertRaisesRegex(ValueError,'循環'):
            planning.load()

    def test_blocked_needs_reason_and_next_step(self):
        self.edit('kume',lambda t:t.update(status='ブロック',blocker='IED未確認',nextAction=''))
        with self.assertRaisesRegex(ValueError,'理由と次の対応'):
            planning.load()

    def test_owner_build_does_not_touch_other_people(self):
        other=self.root/'planning/generated/kaneko.js'
        original=other.read_bytes()
        self.edit('kume',lambda t:t.update(status='作業中',updatedAt='2026-12-04'))
        self.command('build','--owner','kume')
        self.assertEqual(other.read_bytes(),original)
        self.command('check')

    def test_stale_generated_record_is_rejected(self):
        self.edit('kume',lambda t:t.update(handoff=t['handoff']+' 更新'))
        with self.assertRaisesRegex(ValueError,'最新では'):
            self.command('check')

    def test_export_is_one_file_and_runs_scripts_after_dom(self):
        shutil.copy(REPO/'docs/calendar.html',self.root/'docs/calendar.html')
        target=self.root/'standalone.html'
        self.command('export','--output',str(target))
        html=target.read_text()
        self.assertNotIn('<script src=',html)
        self.assertNotIn('<link rel="stylesheet"',html)
        self.assertLess(html.index('id="task-detail"'),html.index('<script>'))
        self.assertIn('w11-fujishiro',html)


if __name__=='__main__':
    unittest.main()
