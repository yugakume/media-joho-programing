(() => {
  'use strict';
  const plan = window.TEAM_PLAN;
  const records = window.TEAM_RECORDS;
  if (!plan || !records || plan.team.members.some(m => !records[m.id])) {
    document.getElementById('task-heading').textContent = '記録を読み込めませんでした。リポジトリ全体を取得するか、単体HTML版を使ってください。';
    return;
  }
  const members = new Map(plan.team.members.map(m => [m.id,m]));
  const tasks = new Map(Object.values(records).flat().map(t => [t.id,t]));
  const weeks = new Map(plan.weeks.map(w => [w.id,w]));
  const board = document.getElementById('weeks');
  const detail = document.getElementById('task-detail');
  const buttons = new Map();
  const text = (id,value) => {document.getElementById(id).textContent=value;};
  const element = (tag,cls,value) => {
    const node=document.createElement(tag);
    if(cls) node.className=cls;
    if(value!==undefined) node.textContent=value;
    return node;
  };
  const today = new Intl.DateTimeFormat('en-CA',{timeZone:'Asia/Tokyo',year:'numeric',month:'2-digit',day:'2-digit'}).format(new Date());
  const current = plan.weeks.find(w => w.start<=today && w.end>=today);
  let selected = null;
  const issues = new Map();
  const monthGrid = document.getElementById('month-days');
  let activeWeek = current || plan.weeks[0];
  let activeDay = current ? today : activeWeek.start;
  let month = new Date(activeDay.slice(0,7) + '-01T00:00:00Z');
  const issueStatus = issue => issue.state === 'open' ? 'Issue未終了' :
    issue.state_reason === 'completed' ? 'Issue完了' : 'Issue終了';
  const status = task => issues.has(task.id) ? issueStatus(issues.get(task.id)) : task.status;

  function renderMonth() {
    const year = month.getUTCFullYear();
    const index = month.getUTCMonth();
    text('month-heading', year + '年' + (index + 1) + '月');
    monthGrid.replaceChildren();
    for (const name of ['月','火','水','木','金','土','日']) {
      monthGrid.append(element('span','weekday',name));
    }
    const offset = (month.getUTCDay() + 6) % 7;
    for (let i = 0; i < offset; i++) monthGrid.append(element('span','empty-day'));
    const last = new Date(Date.UTC(year,index+1,0)).getUTCDate();
    for (let day = 1; day <= last; day++) {
      const date = new Date(Date.UTC(year,index,day)).toISOString().slice(0,10);
      const week = plan.weeks.find(w => w.start <= date && date <= w.end);
      const button = element('button','calendar-day',day);
      button.type = 'button';
      button.setAttribute('aria-pressed',String(date === activeDay));
      if (date === today) button.setAttribute('aria-current','date');
      const deadline = date === '2027-02-16';
      button.setAttribute('aria-label',date + (week ? ' ' + week.title : '') + (deadline ? ' レポート締切' : ''));
      if (deadline) button.append(element('span','day-label','締切'));
      else if (week) {
        button.classList.add('planned');
        if (date === week.start) button.append(element('span','day-label',week.id.toUpperCase()));
      }
      button.addEventListener('click',() => {
        activeDay = date;
        activeWeek = week;
        if (week) { renderBoard(); choose(week.id+'-'+plan.team.members[0].id); }
        else renderBoard();
        for (const cell of monthGrid.querySelectorAll('button')) cell.setAttribute('aria-pressed',String(cell === button));
      });
      monthGrid.append(button);
    }
  }

  function changeMonth(delta) {
    month = new Date(Date.UTC(month.getUTCFullYear(),month.getUTCMonth()+delta,1));
    renderMonth();
  }
  document.getElementById('previous-month').addEventListener('click',()=>changeMonth(-1));
  document.getElementById('next-month').addEventListener('click',()=>changeMonth(1));

  function renderBoard() {
    board.replaceChildren();
    buttons.clear();
    const done = [...tasks.values()].filter(task=>['完了','Issue完了'].includes(status(task))).length;
    text('progress',`完了 ${done}/${tasks.size}件`);
    if (!activeWeek) {
      board.append(element('p','meta','この日に割り当てられた週次作業はありません。'));
      detail.hidden = true;
      return;
    }
    detail.hidden = false;
    plan.weeks.filter(w=>w.id===activeWeek.id).forEach(w => {
      const index = plan.weeks.indexOf(w);
      const section=element('section','week'+(current?.id===w.id?' week-current':''));
      const heading=element('div','week-heading');
      const h=element('h3',null,`W${String(index+1).padStart(2,'0')} ${w.title}`);
      h.id='week-'+w.id;section.setAttribute('aria-labelledby',h.id);
      heading.append(h,element('span','week-dates',`${w.start} 〜 ${w.end}`));
      if(current?.id===w.id) heading.append(element('span','current-label','今週'));
      section.append(heading,element('p','week-goal',w.goal));
      const grid=element('div','task-grid');
      plan.team.members.forEach(member => {
        const task=tasks.get(w.id+'-'+member.id);
        const button=element('button','task-card');button.type='button';button.id='card-'+task.id;
        button.setAttribute('aria-pressed',String(selected===task.id));button.setAttribute('aria-controls','task-detail');
        button.setAttribute('aria-label',`${w.start}、${member.name}：${task.label}。${status(task)}。詳細を開く`);
        const state=element('span','status',status(task));state.dataset.state=status(task);
        button.append(element('span','task-owner',member.name),element('span','task-title',task.label),state);
        button.addEventListener('click',()=>choose(task.id,true));
        buttons.set(task.id,button);grid.append(button);
      });
      section.append(grid);board.append(section);
    });
  }
  function choose(id,scroll=false) {
    const task=tasks.get(id);if(!task)return;
    selected=id;
    const member=members.get(task.owner),w=weeks.get(task.weekId);
    if (activeWeek?.id !== w.id) {
      activeWeek = w;
      activeDay = w.start;
      month = new Date(w.start.slice(0,7) + '-01T00:00:00Z');
      renderMonth();
    }
    if (!buttons.has(id)) renderBoard();
    for(const [key,button] of buttons) button.setAttribute('aria-pressed',String(key===id));
    text('task-id',id.toUpperCase());text('task-heading',task.label);
    text('task-status',status(task));
    document.getElementById('task-status').dataset.state=status(task);
    const issueContainer = document.getElementById('task-issue');
    issueContainer.replaceChildren();
    const issue = issues.get(id);
    if (issue) {
      const link = element('a','dep','GitHub Issue #' + issue.number);
      link.href = plan.team.repository + '/issues/' + issue.number;
      issueContainer.append(link);
    }
    text('task-owner',`${member.name} / ${member.role} · ${w.start}〜${w.end}`);
    text('week-goal',w.goal);text('task-deliverable',task.deliverable);text('task-acceptance',task.acceptance);
    const steps=document.getElementById('task-steps');steps.replaceChildren(...task.steps.map(step=>element('li',null,step)));
    const deps=document.getElementById('dependencies');deps.replaceChildren();
    if(!task.dependencies.length) deps.append(element('p','meta','なし。既存の実装と共有仕様を確認して開始。'));
    task.dependencies.forEach(dep=>{
      const other=tasks.get(dep.id),owner=members.get(other.owner);
      const a=element('a','dep',`${owner.name} / ${other.label} · ${status(other)}（${dep.kind==='integration'?'結合前に確認。独立作業は先に進められる':'着手前に確認'}）`);
      a.href='#'+dep.id;
      a.addEventListener('click',event=>{event.preventDefault();choose(dep.id,true);});
      deps.append(a);
    });
    text('boundary',member.boundary);
    const paths=document.getElementById('paths');paths.replaceChildren(...member.paths.map(path=>element('li',null,path)));
    const record=[];
    record.push('更新日：'+(task.updatedAt||'未記録'));
    record.push('証拠・実行結果：'+(task.evidence.length?'\n'+task.evidence.join('\n'):'未記録'));
    record.push('確認者：'+(task.reviewedBy?members.get(task.reviewedBy).name+' / '+task.reviewedAt:'未確認'));
    if(task.blocker)record.push('詰まり：'+task.blocker);
    if(task.nextAction)record.push('次の対応：'+task.nextAction);
    record.push('引継ぎ：'+(task.handoff||'未記録'));
    record.push('記録ファイル：planning/tasks/'+task.owner+'.json');
    record.push('確認を依頼する人：'+members.get(member.reviewer).name);
    text('record',record.join('\n\n'));
    document.getElementById('task-prompt').value=task.prompt;
    text('copy-result','');
    if(location.hash!=='#'+id){try{history.replaceState(null,'','#'+id);}catch(_){/* Local file viewers may deny history updates. */}}
    if(scroll){
      if(window.matchMedia('(max-width: 1000px)').matches)detail.scrollIntoView({block:'start'});
      else detail.scrollTop=0;
    }
  }
  document.getElementById('copy-prompt').addEventListener('click',async()=>{
    const prompt=document.getElementById('task-prompt');
    const value=prompt.value;
    try{
      if(!navigator.clipboard?.writeText)throw new Error('clipboard unavailable');
      await navigator.clipboard.writeText(value);
      if(prompt.value===value)text('copy-result','依頼文をコピーしました。自分のClaude / Codexに貼り付けてください。');
    }catch(_){
      prompt.focus();prompt.select();
      text('copy-result','依頼文を選択しました。コピー操作で取得してください。');
    }
  });
  document.getElementById('return-to-calendar').addEventListener('click',()=>{
    const button=buttons.get(selected);
    if(button){button.scrollIntoView({block:'center'});button.focus({preventScroll:true});}
  });
  window.addEventListener('hashchange',()=>choose(location.hash.slice(1),true));
  renderMonth();
  renderBoard();
  const initial=location.hash.slice(1);
  choose(tasks.has(initial)?initial:(current?.id||plan.weeks[0].id)+'-'+plan.team.members[0].id);

  let syncing = false;
  async function syncIssues() {
    if (syncing) return;
    syncing = true;
    const repo = new URL(plan.team.repository).pathname;
    const found = new Map();
    try {
      for (let page = 1; ; page++) {
        const url = 'https://api.github.com/repos' + repo + '/issues?state=all&per_page=100&page=' + page;
        const response = await fetch(url,{signal:AbortSignal.timeout(10000)});
        if (!response.ok) throw new Error('GitHub ' + response.status);
        const items = await response.json();
        for (const issue of items) {
          const id = issue.title.match(/^\[(w\d+-[a-z]+)\]/i)?.[1].toLowerCase();
          if (issue.pull_request || !tasks.has(id)) continue;
          if (!found.has(id) || issue.number < found.get(id).number) found.set(id,issue);
        }
        if (items.length < 100) break;
      }
      issues.clear();
      for (const [id,issue] of found) issues.set(id,issue);
      text('issue-sync', 'GitHub更新 ' + new Intl.DateTimeFormat('ja-JP',{timeZone:'Asia/Tokyo',hour:'2-digit',minute:'2-digit'}).format(new Date()) + ' JST');
      if (activeWeek && selected) {
        for (const [id,button] of buttons) {
          const state = status(tasks.get(id));
          const badge = button.querySelector('.status');
          badge.textContent = state;
          badge.dataset.state = state;
          button.setAttribute('aria-label', members.get(tasks.get(id).owner).name + '：' + tasks.get(id).label + '。' + state);
        }
        const done = [...tasks.values()].filter(task=>['完了','Issue完了'].includes(status(task))).length;
        text('progress',`完了 ${done}/${tasks.size}件`);
        const prompt = document.getElementById('task-prompt');
        if (document.activeElement !== prompt) choose(selected);
      }
    } catch (_) {
      text('issue-sync', issues.size ? 'GitHubに接続できません。前回取得した状態を表示中。' : 'GitHubに接続できません。保存済みの記録を表示中。');
    } finally {
      syncing = false;
    }
  }
  syncIssues();
  window.setInterval(()=>{if (!document.hidden) syncIssues();},120000);
  document.addEventListener('visibilitychange',()=>{if (!document.hidden) syncIssues();});
})();
