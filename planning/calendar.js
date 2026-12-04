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
  const done = [...tasks.values()].filter(t=>t.status==='完了').length;
  const unknown = [...tasks.values()].filter(t=>t.status==='未確認').length;
  text('progress',`担当成果 ${done}/${tasks.size} 完了 · 未確認 ${unknown}`);
  function renderBoard() {
    plan.weeks.forEach((w,index) => {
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
        button.setAttribute('aria-pressed','false');button.setAttribute('aria-controls','task-detail');
        button.setAttribute('aria-label',`${w.start}、${member.name}：${task.label}。${task.status}。詳細を開く`);
        const state=element('span','status',task.status);state.dataset.state=task.status;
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
    for(const [key,button] of buttons) button.setAttribute('aria-pressed',String(key===id));
    text('task-id',id.toUpperCase());text('task-heading',task.label);
    text('task-status',task.status);document.getElementById('task-status').dataset.state=task.status;
    text('task-owner',`${member.name} / ${member.role} · ${w.start}〜${w.end}`);
    text('week-goal',w.goal);text('task-deliverable',task.deliverable);text('task-acceptance',task.acceptance);
    const steps=document.getElementById('task-steps');steps.replaceChildren(...task.steps.map(step=>element('li',null,step)));
    const deps=document.getElementById('dependencies');deps.replaceChildren();
    if(!task.dependencies.length) deps.append(element('p','meta','なし。既存の実装と共有仕様を確認して開始。'));
    task.dependencies.forEach(dep=>{
      const other=tasks.get(dep.id),owner=members.get(other.owner);
      const a=element('a','dep',`${owner.name} / ${other.label} · ${other.status}（${dep.kind==='integration'?'結合前に確認。独立作業は先に進められる':'着手前に確認'}）`);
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
  renderBoard();
  const initial=location.hash.slice(1);
  choose(tasks.has(initial)?initial:(current?.id||plan.weeks[0].id)+'-'+plan.team.members[0].id);
})();
