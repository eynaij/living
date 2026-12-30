(()=>{var X=(s,n=document)=>n.querySelector(s);var j=(s="id")=>`${s}_${Date.now().toString(36)}${Math.random().toString(36).slice(2,7)}`,A=(s)=>String(s).padStart(2,"0"),Ds=(s,n,t)=>Math.min(t,Math.max(n,s)),$s=(s,n=(t)=>t)=>s.reduce((t,a)=>t+n(a),0);function h(s){return String(s??"").replaceAll("&","&amp;").replaceAll("<","&lt;").replaceAll(">","&gt;").replaceAll('"',"&quot;").replaceAll("'","&#039;")}var p=(s,n="")=>`<svg class="icon ${n}" aria-hidden="true"><use href="#i-${s}"></use></svg>`,q=(s)=>new Date(s.getFullYear(),s.getMonth(),s.getDate()),_=(s,n)=>new Date(s.getFullYear(),s.getMonth(),s.getDate()+n),os=(s,n)=>new Date(s.getTime()+n*60000),L=(s)=>`${s.getFullYear()}-${A(s.getMonth()+1)}-${A(s.getDate())}`;function V(s){let[n,t,a]=s.split("-").map(Number);return new Date(n,t-1,a)}var wn=(s,n)=>L(s)===L(n),H=(s)=>wn(s,new Date);function ts(s,n=1){let t=q(s),a=(t.getDay()-n+7)%7;return _(t,-a)}function E(s,n=0){let t=new Date(s.getFullYear(),s.getMonth(),s.getDate(),n,0,0,0);return{start:t,end:_(t,1)}}var as=["日","一","二","三","四","五","六"];function F(s,n=!1){let t=`${s.getMonth()+1}月${s.getDate()}日`;return n?`${s.getFullYear()}年${t}`:t}function Us(s){return`${s.getMonth()+1}/${s.getDate()}`}var C=(s)=>`${A(s.getHours())}:${A(s.getMinutes())}`;function gs(s,n){let t=V(s),[a,i]=String(n||"00:00").split(":").map(Number);return new Date(t.getFullYear(),t.getMonth(),t.getDate(),a||0,i||0,0,0)}function ls(s){let n=q(new Date),t=Math.round((q(s)-n)/86400000);if(t===0)return"今天";if(t===1)return"明天";if(t===-1)return"昨天";if(t>1&&t<7)return`${t} 天后`;if(t<-1&&t>-7)return`${Math.abs(t)} 天前`;return F(s)}function _s(s,n){let t=q(s);return os(t,n)}function R(s,n){return Math.max(0,Math.round((n.getTime()-s.getTime())/60000))}function D(s,n={}){let t=Math.max(0,Math.round(s));if(t<1)return n.zero??"0m";let a=Math.floor(t/60),i=t%60;if(n.compact){if(a===0)return`${i}m`;if(i===0)return`${a}h`;return`${a}h`}if(a===0)return`${i}m`;if(i===0)return`${a}h`;return`${a}h ${i}m`}function T(s){let n=Math.max(0,Math.floor(s)),t=Math.floor(n/3600),a=Math.floor(n%3600/60),i=n%60;return t>0?`${t}:${A(a)}:${A(i)}`:`${A(a)}:${A(i)}`}function Y(s,n=new Date){return s.end?new Date(s.end):n}function is(s,n,t,a=new Date){let i=new Date(s.start),c=Y(s,a),o=Math.max(i.getTime(),n.getTime()),l=Math.min(c.getTime(),t.getTime());return Math.max(0,Math.round((l-o)/60000))}function Cs(s,n,t,a=new Date){return s.filter((i)=>{let c=new Date(i.start),o=Y(i,a);return c<t&&o>n})}function Gs(s,n){let t=JSON.stringify(n,null,2);if(window.ZhishiAndroid&&window.ZhishiAndroid.exportJSON)try{window.ZhishiAndroid.exportJSON(s,t);return}catch(o){console.warn("native export failed",o)}let a=new Blob([t],{type:"application/json"}),i=URL.createObjectURL(a),c=document.createElement("a");c.href=i,c.download=s,document.body.appendChild(c),c.click(),c.remove(),setTimeout(()=>URL.revokeObjectURL(i),1000)}function Ks(s){return new Promise((n,t)=>{let a=new FileReader;a.onload=()=>n(String(a.result)),a.onerror=t,a.readAsText(s)})}var fn=[{id:"cat_sleep",name:"睡眠",color:"#7c8cf8"},{id:"cat_work",name:"主业",color:"#5b9cff"},{id:"cat_side",name:"副业",color:"#a78bfa"},{id:"cat_learn",name:"学习",color:"#34d399"},{id:"cat_english",name:"英语",color:"#a3e635"},{id:"cat_code",name:"编程",color:"#2dd4bf"},{id:"cat_fun",name:"娱乐",color:"#fb923c"},{id:"cat_meal",name:"用餐",color:"#fb7185"},{id:"cat_house",name:"家务",color:"#d4a373"},{id:"cat_exercise",name:"运动",color:"#22d3ee"},{id:"cat_commute",name:"通勤",color:"#94a3b8"},{id:"cat_rest",name:"休息",color:"#a1a1aa"}],Mn=[{id:"plan_year",title:"2026 年度目标",parentId:null,weight:100,targetMin:null,categoryId:"cat_learn",note:"把时间投向真正重要的事，少收集，多弄懂。"},{id:"plan_work",title:"Q4 核心项目",parentId:"plan_year",weight:36,targetMin:7200,categoryId:"cat_work",note:"季度主线：交付稳定、可衡量的核心功能。"},{id:"plan_work_a",title:"需求评审与排期",parentId:"plan_work",weight:30,targetMin:900,categoryId:"cat_work",note:""},{id:"plan_work_b",title:"核心功能开发",parentId:"plan_work",weight:70,targetMin:4800,categoryId:"cat_work",note:""},{id:"plan_english",title:"英语进阶 · 听说自由",parentId:"plan_year",weight:16,targetMin:1200,categoryId:"cat_english",note:"每天 30 分钟精听，周末做一次复述。"},{id:"plan_side",title:"副业产品上线",parentId:"plan_year",weight:20,targetMin:1800,categoryId:"cat_code",note:"从原型到可用版本，小步上线。"},{id:"plan_run",title:"半马训练计划",parentId:"plan_year",weight:12,targetMin:900,categoryId:"cat_exercise",note:"每周三次，循序渐进。"},{id:"plan_read",title:"阅读 12 本书",parentId:"plan_year",weight:16,targetMin:1800,categoryId:"cat_learn",note:"读完之后，留下一页自己的话。"}],Os=["主业 · 需求评审","主业 · 深度工作","主业 · 项目推进","主业 · 方案设计"],en=["主业 · 功能开发","主业 · 代码评审","主业 · 问题排查","主业 · 联调测试"],zs=["阅读《深度工作》","阅读《纳瓦尔宝典》","课程 · 产品思维","整理读书笔记"],Vs=["副业 · 产品开发","副业 · 原型设计","副业 · 用户访谈"],kn=["跑步 5 公里","力量训练","拉伸与恢复"],As=["纪录片 · 地球脉动","播客 · 代码之外","和朋友聊天"];function m(s,n,t,a,i,c,o,l={}){let v=new Date(s.getFullYear(),s.getMonth(),s.getDate(),n,t,0,0),$=new Date(s.getFullYear(),s.getMonth(),s.getDate(),a,i,0,0);return{id:j("rec"),title:c,categoryId:o,start:v.toISOString(),end:$.toISOString(),note:l.note||"",planId:l.planId||""}}function Es(s){let n=s.getDay(),t=n===0||n===6,a=s.getDate(),i=[],c=(o)=>o[a%o.length];if(!t){if(i.push(m(s,0,12,7,8,"睡眠","cat_sleep",{note:"7 小时整觉"}),m(s,7,22,7,48,"早餐","cat_meal"),m(s,8,0,8,38,"通勤 · 地铁","cat_commute",{note:"地铁 4 号线，顺路听播客"})),[1,3,5].includes(n))i.push(m(s,8,6,8,30,"播客 · 代码之外","cat_fun",{note:"与通勤时间重叠"}));if(i.push(m(s,9,0,11,52,c(Os),"cat_work",{planId:c(Os)==="主业 · 需求评审"?"plan_work_a":"plan_work_b",note:"无会议，专注推进"}),m(s,12,0,12,34,"午餐","cat_meal"),m(s,12,34,13,5,"午休","cat_rest"),m(s,13,20,18,2,c(en),"cat_work",{planId:"plan_work_b"})),[1,3,5].includes(n))i.push(m(s,18,20,19,2,c(kn),"cat_exercise",{planId:"plan_run"}));if(i.push(m(s,19,8,19,36,"晚餐","cat_meal")),[2,4].includes(n))i.push(m(s,19,40,19,58,"整理房间","cat_house"));if(i.push(m(s,20,0,20,52,c(zs),"cat_learn",{planId:"plan_read"})),[2,4,0].includes(n))i.push(m(s,21,0,21,30,"英语精听 30 分钟","cat_english",{planId:"plan_english"}));if([1,3,5].includes(n))i.push(m(s,21,36,22,52,c(Vs),"cat_code",{planId:"plan_side"}));i.push(m(s,22,58,23,18,c(As),"cat_fun"),m(s,23,18,23,42,"睡前放松","cat_rest"))}else{if(i.push(m(s,0,45,8,5,"睡眠","cat_sleep",{note:"周末补觉"}),m(s,8,25,8,55,"早餐","cat_meal"),m(s,9,30,10,35,n===6?"跑步 8 公里":"骑行 20 公里","cat_exercise",{planId:"plan_run"}),m(s,11,0,11,55,c(zs),"cat_learn",{planId:"plan_read"}),m(s,12,5,12,45,"午餐","cat_meal"),m(s,14,0,15,25,c(As),"cat_fun"),m(s,15,40,16,20,"打扫与收纳","cat_house"),m(s,16,30,17,50,c(Vs),"cat_code",{planId:"plan_side"}),m(s,18,20,18,55,"晚餐","cat_meal"),m(s,20,0,21,5,c(zs),"cat_learn",{planId:"plan_read"})),n===0)i.push(m(s,21,15,21,45,"英语精听 30 分钟","cat_english",{planId:"plan_english"}));else i.push(m(s,21,15,22,35,"纪录片 · 地球脉动","cat_fun"));i.push(m(s,22,40,23,10,"睡前放松","cat_rest"))}return i}function mn(s){let n=s.getHours(),t="主业 · 深度工作",a="cat_work",i="plan_work_b",c="正在专注……";if(n<6)t="睡眠",a="cat_sleep",i="",c="夜间休息";else if(n<9)t="晨间阅读",a="cat_learn",i="plan_read",c="早起读几页书";else if(n>=12&&n<14)t="午餐",a="cat_meal",i="",c="";else if(n>=18&&n<20)t="晚间运动",a="cat_exercise",i="plan_run",c="动一动，恢复精力";else if(n>=20&&n<23)t="副业 · 产品开发",a="cat_code",i="plan_side",c="趁晚上推进一小步";else if(n>=23)t="夜间阅读",a="cat_learn",i="plan_read",c="";let o=q(s),l=new Date(Math.max(o.getTime(),s.getTime()-1080000));return{id:j("rec"),title:t,categoryId:a,start:l.toISOString(),end:null,note:c,planId:i}}function Dn(s){let n=(a)=>L(_(s,a)),t=(a)=>_(s,-a).toISOString();return[{id:j("todo"),title:"完成本周核心需求交付",quadrant:1,done:!1,categoryId:"cat_work",planId:"plan_work_b",due:n(0),estimateMin:120,createdAt:t(2)},{id:j("todo"),title:"回复客户的关键邮件",quadrant:1,done:!1,categoryId:"cat_work",planId:"plan_work_b",due:n(0),estimateMin:20,createdAt:t(1)},{id:j("todo"),title:"修复线上登录异常",quadrant:1,done:!0,categoryId:"cat_code",planId:"plan_side",due:n(-1),estimateMin:60,createdAt:t(3),completedAt:t(1)},{id:j("todo"),title:"英语精听 30 分钟",quadrant:2,done:!1,categoryId:"cat_english",planId:"plan_english",due:n(0),estimateMin:30,createdAt:t(2)},{id:j("todo"),title:"副业产品原型评审",quadrant:2,done:!1,categoryId:"cat_code",planId:"plan_side",due:n(2),estimateMin:45,createdAt:t(1)},{id:j("todo"),title:"跑步 8 公里",quadrant:2,done:!0,categoryId:"cat_exercise",planId:"plan_run",due:n(-1),estimateMin:50,createdAt:t(4),completedAt:t(2)},{id:j("todo"),title:"阅读 30 页《深度工作》",quadrant:2,done:!1,categoryId:"cat_learn",planId:"plan_read",due:n(1),estimateMin:30,createdAt:t(1)},{id:j("todo"),title:"提交上周差旅报销",quadrant:3,done:!1,categoryId:"cat_work",planId:"",due:n(1),estimateMin:15,createdAt:t(2)},{id:j("todo"),title:"整理周会纪要并同步",quadrant:3,done:!1,categoryId:"cat_work",planId:"plan_work_b",due:n(0),estimateMin:20,createdAt:t(0)},{id:j("todo"),title:"预约牙医复诊",quadrant:3,done:!1,categoryId:"cat_house",planId:"",due:n(3),estimateMin:10,createdAt:t(1)},{id:j("todo"),title:"整理桌面与下载文件夹",quadrant:4,done:!0,categoryId:"cat_house",planId:"",due:n(-2),estimateMin:15,createdAt:t(5),completedAt:t(3)},{id:j("todo"),title:"看一集纪录片",quadrant:4,done:!1,categoryId:"cat_fun",planId:"",due:n(1),estimateMin:45,createdAt:t(0)},{id:j("todo"),title:"给绿植浇水",quadrant:4,done:!1,categoryId:"cat_house",planId:"",due:n(0),estimateMin:5,createdAt:t(0)}]}function js(s=new Date){let n=q(s),t=[];for(let c=13;c>=1;c-=1)t.push(...Es(_(n,-c)));let a=Es(n);for(let c of a){let o=new Date(c.start);if(o>=s)continue;let l=new Date(c.end),v=l>s?s:l;if(v.getTime()-o.getTime()<120000)continue;t.push({...c,end:v.toISOString()})}return t.push(mn(s)),{version:2,rev:1,updatedAt:s.getTime(),settings:{theme:"dark",accent:"amber",weekStart:1,dayStart:0},categories:fn,plans:Mn,todos:Dn(n),records:t}}var Ms="zhishi.state.v2",Un="zhishi.sync.v2";function ps(s){return s&&typeof s==="object"&&s.version===2&&Array.isArray(s.categories)&&Array.isArray(s.plans)&&Array.isArray(s.records)&&Array.isArray(s.todos)&&s.settings}function _n(){try{let n=localStorage.getItem(Ms);if(n){let t=JSON.parse(n);if(ps(t))return t}}catch(n){console.warn("Failed to load 知时 state",n)}let s=js();try{localStorage.setItem(Ms,JSON.stringify(s))}catch(n){console.warn("Failed to persist seed",n)}return s}class Rs{constructor(){if(this.state=_n(),this.listeners=new Set,this.tabId=j("tab"),this.channel=null,"BroadcastChannel"in window)this.channel=new BroadcastChannel(Un),this.channel.addEventListener("message",(s)=>this.handleRemote(s.data));window.addEventListener("storage",(s)=>{if(s.key!==Ms||!s.newValue)return;try{let n=JSON.parse(s.newValue);if(ps(n))this.applyRemote(n)}catch{}})}subscribe(s){return this.listeners.add(s),()=>this.listeners.delete(s)}emit(s="local"){for(let n of this.listeners)n(this.state,s)}persist(){try{localStorage.setItem(Ms,JSON.stringify(this.state))}catch(s){console.warn("Failed to persist 知时 state",s)}}commit(s,{broadcast:n=!0}={}){if(s(this.state),this.state.rev=(this.state.rev||0)+1,this.state.updatedAt=Date.now(),this.persist(),this.emit("local"),n)this.channel?.postMessage({type:"state",source:this.tabId,state:this.state})}replaceState(s,{broadcast:n=!0,reason:t="local"}={}){if(!ps(s))throw new Error("数据格式不正确");if(this.state={...s,rev:(s.rev||0)+1,updatedAt:Date.now()},this.persist(),this.emit(t),n)this.channel?.postMessage({type:"state",source:this.tabId,state:this.state})}handleRemote(s){if(!s||s.type!=="state"||s.source===this.tabId)return;if(!ps(s.state))return;this.applyRemote(s.state)}applyRemote(s){if(!s||!this.state)return;if((s.rev||0)<=(this.state.rev||0))return;this.state=s,this.persist(),this.emit("remote"),window.dispatchEvent(new CustomEvent("zhishi:remote-sync"))}resetDemo(){let s=js();s.rev=(this.state.rev||0)+1,this.state=s,this.persist(),this.emit("reset"),this.channel?.postMessage({type:"state",source:this.tabId,state:this.state})}exportData(){return{...this.state,exportedAt:new Date().toISOString()}}importData(s){if(!ps(s))throw new Error("不是有效的知时数据文件");this.replaceState(s,{reason:"import"})}}var x=new Rs;var zn={id:"cat_unknown",name:"未分类",color:"#8b8b95"};function W(s,n){return s.categories.find((t)=>t.id===n)||zn}function us(s,n){return s.plans.find((t)=>t.id===n)||null}function jn(s,n){return s.plans.filter((t)=>t.parentId===n)}function qs(s,n){let t=new Set([n]),a=!0;while(a){a=!1;for(let i of s.plans){if(i.parentId&&t.has(i.parentId)&&!t.has(i.id))t.add(i.id),a=!0;if(!i.parentId&&i.id===n)t.add(i.id)}}return t}function Ls(s,n,t=new Date){let a=0;for(let i of s.records)if(i.planId===n)a+=R(new Date(i.start),Y(i,t));for(let i of s.todos)if(i.done&&i.planId===n)a+=i.estimateMin||0;return a}function cs(s,n,t=new Date,a=new Map){if(!n)return 0;if(a.has(n.id))return a.get(n.id);let i=jn(s,n.id),c;if(i.length){let o=i.reduce((l,v)=>l+(v.weight||1),0)||1;c=i.reduce((l,v)=>l+cs(s,v,t,a)*(v.weight||1),0)/o}else if(n.targetMin)c=Ls(s,n.id,t)/n.targetMin*100;else c=n.manualProgress||0;return c=Math.max(0,Math.min(100,Math.round(c))),a.set(n.id,c),c}function Bs(s){return s.plans.filter((n)=>!n.parentId)}function Ts(s,n=new Date){let t=Bs(s);if(!t.length)return 0;let a=new Map,i=t.reduce((c,o)=>c+(o.weight||1),0)||1;return Math.round(t.reduce((c,o)=>c+cs(s,o,n,a)*(o.weight||1),0)/i)}function Is(s,n,t=7,a=new Date){let i=qs(s,n),c=q(a),o=[];for(let l=t-1;l>=0;l-=1){let v=_(c,-l),{start:$,end:b}=E(v,0),f=s.records.reduce((w,g)=>{if(!i.has(g.planId))return w;return w+is(g,$,b,new Date)},0);o.push({date:v,minutes:f})}return o}function Ss(s,n,t=0,a=new Date){let{start:i,end:c}=E(n,t);return Cs(s.records,i,c,a).filter((o)=>new Date(o.start)<c&&Y(o,a)>i).sort((o,l)=>new Date(o.start)-new Date(l.start))}function es(s,n,t=0,a=new Date){let{start:i,end:c}=E(n,t);return s.records.reduce((o,l)=>o+is(l,i,c,a),0)}function qn(s,n,t,a=new Date){return s.records.reduce((i,c)=>i+is(c,n,t,a),0)}function Ns(s,n,t,a=new Date){let i=new Map;for(let c of s.records){let o=is(c,n,t,a);if(o<=0)continue;if(!i.has(c.categoryId))i.set(c.categoryId,{minutes:0,count:0});let l=i.get(c.categoryId);l.minutes+=o,l.count+=1}return[...i.entries()].map(([c,o])=>({category:W(s,c),minutes:o.minutes,count:o.count})).sort((c,o)=>o.minutes-c.minutes)}function ys(s,n,t=7,a=new Date){let i=q(n),c=[];for(let o=t-1;o>=0;o-=1){let l=_(i,-o),{start:v,end:$}=E(l,0);c.push({date:l,minutes:qn(s,v,$,a),byCategory:Ns(s,v,$,a)})}return c}function vs(s){let n=s.todos.length,t=s.todos.filter((a)=>a.done).length;return{total:n,done:t,open:n-t,progress:n?t/n:0}}function sn(s){let n=new Map;for(let t of s.records)n.set(t.categoryId,(n.get(t.categoryId)||0)+1);return n}function nn(s,n,t,a){let i=new Set(t.hiddenCategories||[]);return n.filter((c)=>{if(i.has(c.categoryId))return!1;if(c.end===null)return!0;if(t.hideShort&&R(new Date(c.start),Y(c,a))<5)return!1;return!0})}function Ln(s,n){let t=[...s].sort((i,c)=>new Date(i.start)-new Date(c.start)),a=[];for(let i of t){let c=new Date(i.start),o=Y(i,n),l=a[a.length-1];if(!l||c>=l.end)a.push({items:[i],start:c,end:o});else if(l.items.push(i),o>l.end)l.end=o}return a}function tn(s,n){let t=[...s].sort((i,c)=>new Date(i.start)-new Date(c.start)),a=[];for(let i of t){let c=new Date(i.start),o=Y(i,n),l=a[a.length-1];if(!l||c>=l.end)a.push({items:[i],end:o});else if(l.items.push(i),o>l.end)l.end=o}for(let i of a){let c=[];for(let o of i.items){let l=new Date(o.start),v=Y(o,n),$=c.findIndex((b)=>b<=l);if($===-1)$=c.length,c.push(v);else c[$]=v;o._col=$}for(let o of i.items)o._cols=Math.max(1,c.length)}return s}function Bn(s,n,t){let a=W(s,n.categoryId),i=n.planId?s.plans.find(($)=>$.id===n.planId):null,c=!n.end,o=Math.max(1,Math.floor((t-new Date(n.start))/1000)),l=n.note?`<span class="rf-note" title="${h(n.note)}">${p("note")}</span>`:"",v=i?`<span class="rf-plan" title="${h(i.title)}">${p("target")}${h(i.title)}</span>`:"";return`
    <article class="rec ${c?"rec-running":""}" style="--cat:${a.color}" data-action="open-record" data-id="${n.id}" tabindex="0">
      ${c?`<button class="rec-stop" data-action="stop-record" data-id="${n.id}" aria-label="停止计时">${p("stop")}</button>`:""}
      <div class="rec-top">
        <span class="rec-cat"><span class="rc-dot"></span>${h(a.name)}</span>
      </div>
      <div class="rec-title">${h(n.title)}</div>
      <div class="rec-foot">
        ${l}${v}
        <span class="rf-dur" ${c?`data-live-dur data-start="${n.start}"`:""}>${c?`计时 ${T(o)}`:D(R(new Date(n.start),Y(n,t)))}</span>
      </div>
    </article>
  `}function Nn(s,n,t,a){if(!n.length)return`
      <div class="empty">
        <div class="empty-icon">${p("clock")}</div>
        <strong>这一天还没有记录</strong>
        <span>时间不会凭空消失。点击右下角的 +，或直接选择分类开始计时。</span>
        <button class="btn primary sm" data-action="open-record">${p("plus")}记录第一段时间</button>
      </div>`;return`
    <div class="tl-list">
      ${Ln(n,a).map((c)=>{let o=Math.max(1,c.items.length),l=c.start,v=c.end;return`
          <div class="tl-group">
            <div class="tl-times">
              <span class="t-start">${C(l)}</span>
              <span class="t-end">${!c.items.some(($)=>!$.end)?C(v):"进行中"}</span>
            </div>
            <div class="tl-cards" style="grid-template-columns:repeat(${o},minmax(0,1fr))">
              ${c.items.map(($)=>Bn(s,$,a)).join("")}
            </div>
          </div>`}).join("")}
    </div>
    <button class="btn ghost block" data-action="open-record" style="margin-top:12px;border-style:dashed">${p("plus")}记录一段时间</button>
  `}function Pn(s,n,t,a){let i=Number(s.settings.dayStart)||0,c=54,o=1440,l=1296,v=new Date(t.selectedDate.getFullYear(),t.selectedDate.getMonth(),t.selectedDate.getDate(),i,0,0,0);tn(n,a);let $=[],b=[];for(let r=0;r<24;r+=1){let e=r*60,d=e/60*54;$.push(`<span class="hour-label" style="top:${d}px">${String((i+r)%24).padStart(2,"0")}:00</span>`);let M=e;b.push(`<button class="hour-block" style="top:${d}px;height:54px" data-action="new-record-at" data-minutes="${M}" aria-label="在此时间记录"></button>`)}let f=n.map((r)=>{let e=W(s,r.categoryId),d=new Date(r.start),M=Y(r,a),B=Math.max(0,(d-v)/60000),U=Math.min(1440,(M-v)/60000);if(U<=0||B>=1440)return"";let J=B/60*54,K=Math.max(20,(U-B)/60*54-2),Z=r._col/r._cols*100,ss=100/r._cols,ns=!r.end;return`
        <div class="day-event ${ns?"running":""}" style="--cat:${e.color};top:${J}px;height:${K}px;left:calc(${Z}% + 2px);width:calc(${ss}% - 4px);z-index:2"
          data-action="open-record" data-id="${r.id}" title="${h(r.title)} · ${h(e.name)}">
          <div class="de-title">${h(r.title)}</div>
          <div class="de-time">${C(d)} – ${ns?"进行中":C(M)}</div>
        </div>`}).join(""),w=(a-v)/60000,g=w>=0&&w<=1440,k=w/60*54;return`
    <div class="card day-shell">
      <div class="day-scroll" data-day-scroll>
        <div class="day-inner" style="height:1296px">
          <div class="day-hours" style="height:1296px">${$.join("")}</div>
          <div class="day-canvas" style="height:1296px;--hour-h:54px">
            ${b.join("")}
            ${f}
            ${g?`<div class="now-line" data-now-line style="top:${k}px"><span class="now-tag">${C(a)}</span></div>`:""}
          </div>
        </div>
      </div>
    </div>
    <div class="tl-toolbar"><span class="tl-date-note">${p("clock")}点击空白时段即可快速记录</span><span class="tl-date-note">${n.length} 条记录</span></div>
  `}function Yn(s,n,t,a){let i=Number(s.settings.weekStart)||1,c=ts(t.selectedDate,i),o=Array.from({length:7},(g,k)=>_(c,k)),l=0,v=34,$=816,b=o.map((g)=>{let k=L(g)===L(t.selectedDate);return`
      <button class="week-col-head ${H(g)?"today":""} ${k?"selected":""}" data-action="week-day" data-date="${L(g)}">
        <div class="wh-w">周${as[g.getDay()]}</div>
        <div class="wh-d">${g.getDate()}</div>
      </button>`}).join(""),f=[];for(let g=0;g<24;g+=1)f.push(`<span class="week-hour-label" style="top:${g*34}px">${String(g).padStart(2,"0")}:00</span>`);let w=o.map((g)=>{let{start:k,end:r}={start:new Date(g.getFullYear(),g.getMonth(),g.getDate(),0),end:_(g,1)},e=nn(s,n.filter((U)=>new Date(U.start)<r&&Y(U,a)>k),t,a);tn(e,a);let d=e.map((U)=>{let J=W(s,U.categoryId),K=Math.max(0,(new Date(U.start)-k)/60000),Z=Math.min(1440,(Y(U,a)-k)/60000);if(Z<=0||K>=1440)return"";let ss=K/60*34,ns=Math.max(4,(Z-K)/60*34),N=U._col/U._cols*100,Q=100/U._cols;return`<div class="week-event ${!U.end?"running":""}" style="--cat:${J.color};top:${ss}px;height:${ns}px;left:calc(${N}% + 1px);width:calc(${Q}% - 2px);z-index:2" data-action="open-record" data-id="${U.id}" title="${h(U.title)}"></div>`}).join(""),M=(a-k)/60000/60*34,B=H(g)&&M>=0&&M<=816;return`<div class="week-col" style="height:816px;--week-hour-h:34px">${d}${B?`<div class="week-now" style="top:${M}px"></div>`:""}</div>`}).join("");return`
    <div class="card week-shell">
      <div class="week-scroll" data-week-scroll>
        <div class="week-grid">
          <div class="week-corner"></div>
          ${b}
          <div class="week-hours" style="height:816px">${f.join("")}</div>
          ${w}
        </div>
      </div>
    </div>
    <div class="tl-toolbar"><span class="tl-date-note">${p("calendar")}点击日期进入日视图</span><span class="tl-date-note">重叠记录会并排显示</span></div>
  `}function an(s,n){let t=new Date,a=Number(s.settings.dayStart)||0,i=Number(s.settings.weekStart)||1,c=Ss(s,n.selectedDate,a,t),o=nn(s,c,n,t),l=es(s,n.selectedDate,a,t),v=s.records.find((e)=>!e.end),$=H(n.selectedDate),b=(n.hiddenCategories?.length||0)>0||n.hideShort,f=ts(n.selectedDate,i),w=Array.from({length:7},(e,d)=>_(f,d)),g=s.categories.map((e)=>({category:e,minutes:c.filter((d)=>d.categoryId===e.id).reduce((d,M)=>d+R(new Date(M.start),Y(M,t)),0)})).sort((e,d)=>d.minutes-e.minutes).slice(0,8),k=v?Math.max(1,Math.floor((t-new Date(v.start))/1000)):0,r=w.map((e)=>{return`
        <button class="week-cell ${L(e)===L(n.selectedDate)?"selected":""} ${H(e)?"today":""}" data-action="pick-date" data-date="${L(e)}">
          <span class="wc-w">${as[e.getDay()]}</span>
          <span class="wc-d">${e.getDate()}</span>
          <span class="wc-dot"></span>
        </button>`}).join("");return`
    <header class="page-head tl-hero">
      <div class="tl-hero-top">
        <div>
          <div class="hero-date">
            <h1>${h(F(n.selectedDate))}</h1>
            <span class="weekday">周${as[n.selectedDate.getDay()]}</span>
            ${$?'<span class="today-tag">今天</span>':""}
          </div>
          <div class="hero-sub">
            <span class="sum">已记录 <b>${D(l)}</b></span>
            <span class="divider"></span>
            <span class="sum">${c.length} 条记录</span>
            ${v?`<span class="live-pill"><span class="live-dot"></span>进行中 <span data-live-pill data-start="${v.start}">${T(k)}</span></span>`:""}
          </div>
        </div>
        <div class="hero-actions">
          ${!$?`<button class="icon-btn" data-action="today" aria-label="回到今天" title="回到今天">${p("history")}</button>`:""}
          <button class="icon-btn ${b?"accent":""}" data-action="open-filter" aria-label="筛选" title="筛选">${p("filter")}</button>
          <button class="icon-btn" data-action="jump-date" aria-label="选择日期" title="选择日期">${p("calendar")}</button>
          <button class="icon-btn accent" data-action="open-record" aria-label="记录时间" title="记录时间">${p("plus")}</button>
        </div>
      </div>

      <div class="quick-strip">
        ${g.map(({category:e,minutes:d})=>`
          <button class="quick-cat" style="--cat:${e.color}" data-action="quick-cat" data-id="${e.id}" title="开始记录 ${h(e.name)}">
            <span class="qc-dot">${h(e.name.slice(0,1))}</span>
            <span>
              <span class="qc-name">${h(e.name)}</span><br/>
              <span class="qc-time">${d?D(d):"未记录"}</span>
            </span>
            <span class="qc-play">${p("play")}</span>
          </button>`).join("")}
      </div>

      <div class="week-row">
        <button class="week-nav" data-action="prev-week" aria-label="上一周">${p("chevron-left")}</button>
        <div class="week-strip">${r}</div>
        <button class="week-nav" data-action="next-week" aria-label="下一周">${p("chevron-right")}</button>
      </div>

      <div class="tl-toolbar">
        <div class="segmented">
          <button class="seg ${n.timelineMode==="block"?"active":""}" data-action="tl-mode" data-mode="block">${p("list")}块视图</button>
          <button class="seg ${n.timelineMode==="day"?"active":""}" data-action="tl-mode" data-mode="day">${p("clock")}日视图</button>
          <button class="seg ${n.timelineMode==="week"?"active":""}" data-action="tl-mode" data-mode="week">${p("grid")}周视图</button>
        </div>
        <div class="tl-date-note">${p("layer")}${o.length} 条显示</div>
      </div>
      <input type="date" class="date-jump" data-date-jump value="${L(n.selectedDate)}" tabindex="-1" aria-hidden="true" />
    </header>

    ${n.timelineMode==="day"?Pn(s,o,n,t):n.timelineMode==="week"?Yn(s,s.records,n,t):Nn(s,o,n,t)}
  `}function Jn(s,n){let t=new Date,a=Number(n.statsOffset)||0,i=Number(s.settings.weekStart)||1,c=Number(s.settings.dayStart)||0,o=n.statsPeriod;if(o==="week"){let b=_(ts(t,i),a*7),f=new Date(b.getFullYear(),b.getMonth(),b.getDate(),0,0,0,0),w=_(f,7);return{start:f,end:w,label:a===0?"本周":`${Us(f)} – ${Us(_(w,-1))}`,rangeLabel:`${F(f)} – ${F(_(w,-1))}`,canNext:a<0}}if(o==="month"){let b=new Date(t.getFullYear(),t.getMonth()+a,1),f=b,w=new Date(b.getFullYear(),b.getMonth()+1,1);return{start:f,end:w,label:a===0?"本月":`${f.getFullYear()}年${f.getMonth()+1}月`,rangeLabel:`${f.getFullYear()}年${f.getMonth()+1}月`,canNext:a<0}}let l=_(q(t),a),{start:v,end:$}=E(l,c);return{start:v,end:$,label:a===0?"今天":ls(l),rangeLabel:`${F(l)} 周${as[l.getDay()]}`,canNext:a<0}}function cn(s,n,t){let i=2*Math.PI*82,c=0,o=0.55;return`
    <div class="donut-wrap">
      <svg viewBox="0 0 220 220" role="img" aria-label="分类时间占比">
        <circle class="donut-track" cx="110" cy="110" r="${82}" fill="none" stroke-width="24"/>
        ${s.map((v)=>{let $=t==="count"?v.count:v.minutes,b=n>0?$/n*100:0,f=Math.max(0,b-o),w=`${f} ${100-f}`,g=`<circle class="donut-seg" cx="110" cy="110" r="82" fill="none" stroke="${v.category.color}"
        stroke-width="24" pathLength="100" stroke-dasharray="${w}" stroke-dashoffset="${-c}"
        stroke-linecap="butt"></circle>`;return c+=b,g}).join("")}
      </svg>
      <div class="donut-center">
        <span class="dc-label">${t==="count"?"记录数":"总时长"}</span>
        <span class="dc-value">${t==="count"?n:D(n)}</span>
        <span class="dc-sub">${t==="count"?"次记录":`${s.length} 个分类`}</span>
      </div>
    </div>`}function on(s,n){let t=new Date,a=Jn(s,n),i=Ns(s,a.start,a.end,t),c=$s(i,(d)=>d.minutes),o=$s(i,(d)=>d.count),l=n.statsMetric==="count"?"count":"duration",v=l==="count"?o:c,$=[...i].sort((d,M)=>l==="count"?M.count-d.count:M.minutes-d.minutes),b=Math.max(1,...$.map((d)=>l==="count"?d.count:d.minutes)),f=$.map((d)=>{let M=l==="count"?d.count:d.minutes,B=v>0?M/v*100:0;return`
      <div class="cat-row" style="--cat:${d.category.color}">
        <div class="cat-avatar">${h(d.category.name.slice(0,1))}</div>
        <div class="cat-info">
          <div class="cat-name-line">
            <span class="cat-name">${h(d.category.name)}</span>
            <span class="cat-pct">${B.toFixed(1)}%</span>
          </div>
          <div class="cat-bar"><i style="width:${M/b*100}%"></i></div>
        </div>
        <div class="cat-right">
          <div class="cat-dur">${l==="count"?`${d.count} 次`:D(d.minutes)}</div>
          <div class="cat-count">${l==="count"?D(d.minutes):`${d.count} 条记录`}</div>
        </div>
      </div>`}).join(""),w=(()=>{let d=_(q(a.end),-1);return d>q(t)?q(t):d})(),g=ys(s,w,7,t),k=Math.max(1,...g.map((d)=>d.minutes)),r=$s(g,(d)=>d.minutes),e=`
    <div class="trend-bars">
      ${g.map((d)=>{let M=d.minutes,B=M>0?Math.max(5,M/k*84):3,U=d.byCategory.filter((J)=>J.minutes>0).map((J)=>`<i style="height:${J.minutes/M*100}%;background:${J.category.color}"></i>`).join("");return`
          <div class="trend-col" title="${F(d.date)} · ${D(M)}">
            <span class="trend-total">${M?D(M,{compact:!0}):""}</span>
            <div class="trend-stack" style="height:${B}px">${U||'<i class="empty-bar"></i>'}</div>
            <span class="trend-label ${H(d.date)?"today":""}">周${as[d.date.getDay()]}</span>
          </div>`}).join("")}
    </div>`;return`
    <header class="page-head">
      <div>
        <div class="eyebrow">Insight</div>
        <h1>统计</h1>
        <div class="head-sub">看见时间去了哪里，而不只是过去</div>
      </div>
    </header>

    <section class="card stats-hero">
      <div class="stats-hero-top">
        <div class="segmented">
          <button class="seg ${n.statsPeriod==="today"?"active":""}" data-action="stats-period" data-period="today">今天</button>
          <button class="seg ${n.statsPeriod==="week"?"active":""}" data-action="stats-period" data-period="week">本周</button>
          <button class="seg ${n.statsPeriod==="month"?"active":""}" data-action="stats-period" data-period="month">本月</button>
        </div>
        <div class="stats-period">
          <button class="sp-arrow" data-action="stats-offset" data-delta="-1" aria-label="上一周期">${p("chevron-left")}</button>
          <span class="sp-label">${h(a.label)}</span>
          <button class="sp-arrow" data-action="stats-offset" data-delta="1" aria-label="下一周期" ${a.canNext?"":"disabled"}>${p("chevron-right")}</button>
        </div>
      </div>

      ${$.length?`<div class="stats-main">
              ${cn($,v,l)}
              <div class="stats-legend">${f}</div>
            </div>`:`<div class="stats-main" style="flex-direction:column">
              ${cn([],0,l)}
              <div class="empty" style="width:100%;padding:24px">
                <strong>这段时间还没有记录</strong>
                <span>去时间轴记下第一段，统计会在这里慢慢长出来。</span>
              </div>
            </div>`}

      <div class="stats-hero-top" style="border-top:1px solid var(--line);padding-top:13px">
        <span style="font-size:10.5px;color:var(--muted)">${h(a.rangeLabel)} · ${o} 条记录</span>
        <div class="segmented">
          <button class="seg ${l==="duration"?"active":""}" data-action="stats-metric" data-metric="duration">时长</button>
          <button class="seg ${l==="count"?"active":""}" data-action="stats-metric" data-metric="count">次数</button>
        </div>
      </div>
    </section>

    <section class="card trend-card">
      <div class="section-title">
        <h2>最近 7 天</h2>
        <span class="hint">共 ${D(r)}</span>
      </div>
      ${e}
    </section>

    <section class="card pad" style="display:flex;gap:12px;align-items:flex-start">
      <span class="setting-icon" style="background:var(--accent-soft);color:var(--accent)">${p("sparkle")}</span>
      <div>
        <div style="font-size:12px;font-weight:600;margin-bottom:3px">${$.length?`这段时间投入最多的是「${h($[0].category.name)}」`:"还没有可以复盘的记录"}</div>
        <div style="font-size:10.5px;color:var(--muted);line-height:1.65">
          ${$.length?`共 ${D($[0].minutes)}，占 ${($[0].minutes/c*100).toFixed(1)}%。允许时间重叠后，总时长可能超过 24 小时——这才是真实生活。`:"先从记录一段真实的时间开始，哪怕只有 15 分钟。"}
        </div>
      </div>
    </section>
  `}function z(s,n="check"){let t=document.getElementById("toast-root");if(!t)return;let a=document.createElement("div");a.className="toast",a.innerHTML=`${p(n)}<span>${h(s)}</span>`,t.appendChild(a),setTimeout(()=>{a.classList.add("out"),setTimeout(()=>a.remove(),260)},2400)}var rs=null,hs=null;function ln(){return Boolean(document.querySelector("#overlay-root .sheet-backdrop"))}function G(){let s=document.getElementById("overlay-root");if(!s)return;if(s.innerHTML="",document.body.style.overflow="",hs)document.removeEventListener("keydown",hs),hs=null;if(rs&&typeof rs.focus==="function")rs.focus({preventScroll:!0}),rs=null}function I({title:s,subtitle:n="",body:t="",footer:a="",onMount:i,wide:c=!1}){G(),rs=document.activeElement;let o=document.getElementById("overlay-root");o.innerHTML=`
    <div class="sheet-backdrop" data-sheet-backdrop>
      <section class="sheet" role="dialog" aria-modal="true" aria-label="${h(s)}" style="${c?"width:min(640px,100%)":""}">
        <header class="sheet-head">
          <div class="sh-text">
            <h2>${h(s)}</h2>
            ${n?`<p>${h(n)}</p>`:""}
          </div>
          <button class="sheet-close" data-action="close-sheet" aria-label="关闭">${p("close")}</button>
        </header>
        <div class="sheet-body">${t}</div>
        ${a?`<footer class="sheet-foot">${a}</footer>`:""}
      </section>
    </div>
  `,document.body.style.overflow="hidden";let l=o.querySelector("[data-sheet-backdrop]");if(l.addEventListener("mousedown",(v)=>{if(v.target===l)G()}),hs=(v)=>{if(v.key==="Escape")G()},document.addEventListener("keydown",hs),i)i(o.querySelector(".sheet"),G);return o.querySelector(".sheet")}function S({title:s="确认操作",message:n="",warn:t="",confirmText:a="确认",danger:i=!1,onConfirm:c}){I({title:s,body:`
      <div class="confirm-text">${n}</div>
      ${t?`<div class="confirm-warn">${p("bolt")}<span>${t}</span></div>`:""}
    `,footer:`
      <button class="btn ghost" data-action="close-sheet">取消</button>
      <button class="btn ${i?"danger":"primary"}" data-confirm>${h(a)}</button>
    `,onMount:(o,l)=>{o.querySelector("[data-confirm]").addEventListener("click",()=>{l(),c?.()})}})}var Ps=["#7c8cf8","#5b9cff","#a78bfa","#34d399","#a3e635","#2dd4bf","#22d3ee","#fb923c","#fb7185","#f5c451","#d4a373","#94a3b8","#a1a1aa","#e879f9"],Ys=[{id:1,name:"紧急且重要",desc:"马上做",color:"#ff6b6b"},{id:2,name:"重要不紧急",desc:"计划做",color:"#f5c451"},{id:3,name:"紧急不重要",desc:"尽快处理",color:"#5b9cff"},{id:4,name:"不重要不紧急",desc:"有空再说",color:"#8b8b95"}];function vn(s,n=null,t=0,a=[]){for(let i of s.filter((c)=>(c.parentId||null)===n))a.push({plan:i,depth:t}),vn(s,i.id,t+1,a);return a}function Qn(s){return`${"· ".repeat(s.depth)}${s.plan.title}`}function Js(s,n="",t=new Set){return vn(s.plans).filter((a)=>!t.has(a.plan.id)).map((a)=>`<option value="${a.plan.id}" ${a.plan.id===n?"selected":""}>${h(Qn(a))}</option>`).join("")}function Wn(s,n){return s.categories.map((t)=>`
      <button type="button" class="picker-option ${t.id===n?"selected":""}" data-cat-pick="${t.id}" style="--cat:${t.color}">
        <span class="po-dot"></span>${h(t.name)}
      </button>`).join("")}function Qs(s,n,t="cat"){return`
    <div class="field">
      <label>分类</label>
      <input type="hidden" name="categoryId" value="${h(n)}" />
      <div class="picker" data-picker="${t}">${Wn(s,n)}</div>
    </div>`}function bs({record:s=null,defaults:n={}}={}){let t=x.state,a=new Date,i=Boolean(s),c=t.categories[0]?.id||"",o=s?new Date(s.start):n.start||new Date(a.getTime()-1800000),l=s?s.end?new Date(s.end):null:n.end||a,v=s?.categoryId||n.categoryId||c,$=s?.planId||n.planId||"",b=s?.title||n.title||"",f=s?.note||"",w=s?!s.end:Boolean(n.running),g=`
    <form id="record-form" autocomplete="off">
      <div class="field">
        <label for="rec-title">做了什么</label>
        <input class="input" id="rec-title" name="title" placeholder="例如：主业 · 深度工作" value="${h(b)}" maxlength="80" />
      </div>
      ${Qs(t,v,"rec")}
      <div class="field">
        <label>日期与时间</label>
        <input class="input" type="date" name="date" value="${L(o)}" />
        <div class="field-row" style="margin-top:8px">
          <div class="field" style="margin:0">
            <input class="input" type="time" name="startTime" value="${C(o)}" />
          </div>
          <div class="field" style="margin:0">
            <input class="input" type="time" name="endTime" value="${l?C(l):""}" ${w?"disabled":""} />
          </div>
        </div>
        <div class="field-hint" data-duration-hint></div>
      </div>
      <div class="field">
        <label style="display:flex;align-items:center;justify-content:space-between">
          <span>进行中</span>
          <span class="switch"><input type="checkbox" name="running" ${w?"checked":""} /><i></i></span>
        </label>
        <div class="field-hint">开启后开始实时计时，结束时间会在停止时自动写入。时间允许重叠，例如通勤时听播客。</div>
      </div>
      <div class="field">
        <label for="rec-plan">关联计划</label>
        <select class="input" id="rec-plan" name="planId">
          <option value="">不关联计划</option>
          ${Js(t,$)}
        </select>
      </div>
      <div class="field">
        <label for="rec-note">备注</label>
        <textarea class="textarea" id="rec-note" name="note" placeholder="补充一点上下文，之后回看会更清晰">${h(f)}</textarea>
      </div>
    </form>
  `,k=`
    ${i?`<button class="btn danger" data-delete-record type="button" aria-label="删除记录">${p("trash")}</button>`:""}
    <button class="btn ghost" data-action="close-sheet" type="button">取消</button>
    <button class="btn primary" type="submit" form="record-form">${i?"保存修改":w?"开始计时":"保存记录"}</button>
  `;I({title:i?"编辑时间记录":w?"开始计时":"记录一段时间",subtitle:i?"调整分类、时间或关联计划":"知时允许事件在时间轴上重叠",body:g,footer:k,onMount:(r,e)=>{let d=r.querySelector("#record-form"),M=d.querySelector('input[name="running"]'),B=d.querySelector('input[name="endTime"]'),U=d.querySelector('input[name="startTime"]'),J=d.querySelector('input[name="date"]'),K=d.querySelector("[data-duration-hint]"),Z=d.querySelector("#rec-title"),ss=()=>{if(M.checked){K.textContent="正在计时，停止时会自动记录结束时间。";return}if(!U.value||!B.value){K.textContent="";return}let N=gs(J.value,U.value),Q=gs(J.value,B.value);if(Q<=N)Q=_(Q,1);K.textContent=`时长 ${D((Q-N)/60000)}${Q.getDate()!==N.getDate()?"（跨天）":""}`};M.addEventListener("change",()=>{B.disabled=M.checked,ss();let N=r.querySelector('[type="submit"][form="record-form"]');if(N&&!i)N.textContent=M.checked?"开始计时":"保存记录"}),[U,B,J].forEach((N)=>N.addEventListener("input",ss)),ss(),d.querySelectorAll("[data-cat-pick]").forEach((N)=>{N.addEventListener("click",()=>{d.querySelector('input[name="categoryId"]').value=N.dataset.catPick,d.querySelectorAll("[data-cat-pick]").forEach((ds)=>ds.classList.toggle("selected",ds===N));let Q=W(t,N.dataset.catPick);if(!Z.value.trim()||Z.dataset.auto==="1")Z.value=Q.name==="主业"?"主业 · 专注":Q.name,Z.dataset.auto="1"})}),Z.addEventListener("input",()=>{Z.dataset.auto="0"}),d.addEventListener("submit",(N)=>{N.preventDefault();let Q=Z.value.trim(),ds=d.querySelector('input[name="categoryId"]').value;if(!Q){z("请写下这段时间做了什么","note"),Z.focus();return}if(!J.value||!U.value){z("请选择开始时间","clock");return}let ws=gs(J.value,U.value),O=null;if(!M.checked){if(!B.value){z("请选择结束时间，或开启进行中","clock");return}if(O=gs(J.value,B.value),O<=ws)O=_(O,1);if(O.getTime()-ws.getTime()<60000){z("结束时间需要晚于开始时间","clock");return}}let bn=new Date;if(M.checked){for(let fs of t.records)if(!fs.end&&fs.id!==s?.id){let xn=new Date(fs.start);fs.end=new Date(Math.max(bn.getTime(),xn.getTime()+60000)).toISOString()}}x.commit(()=>{if(s)Object.assign(s,{title:Q,categoryId:ds,start:ws.toISOString(),end:O?O.toISOString():null,note:d.querySelector("#rec-note").value.trim(),planId:d.querySelector("#rec-plan").value});else t.records.push({id:j("rec"),title:Q,categoryId:ds,start:ws.toISOString(),end:O?O.toISOString():null,note:d.querySelector("#rec-note").value.trim(),planId:d.querySelector("#rec-plan").value})}),e(),z(i?"记录已更新":M.checked?"开始计时":"已记录这段时间","clock")});let ns=r.querySelector("[data-delete-record]");if(ns)ns.addEventListener("click",()=>{S({title:"删除这条记录？",message:`「${h(s.title)}」将从时间轴与统计中移除。`,warn:"删除后无法恢复。",confirmText:"删除记录",danger:!0,onConfirm:()=>{x.commit(()=>{t.records=t.records.filter((N)=>N.id!==s.id)}),z("记录已删除","trash")}})})}})}function ms({todo:s=null,defaults:n={}}={}){let t=x.state,a=Boolean(s),i=s?.quadrant||n.quadrant||1,c=s?.categoryId||n.categoryId||t.categories[1]?.id||t.categories[0]?.id,o=s?.planId||n.planId||"",l=s?.title||"",v=s?.due||n.due||L(new Date),$=s?.estimateMin??30,b=Boolean(s?.done),f=`
    <form id="todo-form" autocomplete="off">
      <div class="field">
        <label for="todo-title">待办事项</label>
        <input class="input" id="todo-title" name="title" placeholder="例如：完成本周核心需求交付" value="${h(l)}" maxlength="90" />
      </div>
      <div class="field">
        <label>四象限</label>
        <input type="hidden" name="quadrant" value="${i}" />
        <div class="quad-picker" data-quad-picker>
          ${Ys.map((g)=>`
            <button type="button" class="quad-option ${g.id===i?"selected":""}" data-quad-pick="${g.id}" style="--quad:${g.color}">
              <span class="qo-name">${g.name}</span>
              <span class="qo-desc">${g.desc}</span>
            </button>`).join("")}
        </div>
      </div>
      ${Qs(t,c,"todo")}
      <div class="field">
        <label for="todo-plan">关联计划</label>
        <select class="input" id="todo-plan" name="planId">
          <option value="">不关联计划</option>
          ${Js(t,o)}
        </select>
      </div>
      <div class="field-row">
        <div class="field">
          <label for="todo-due">截止日期</label>
          <input class="input" type="date" id="todo-due" name="due" value="${v}" />
        </div>
        <div class="field">
          <label for="todo-estimate">预计时长（分钟）</label>
          <input class="input" type="number" id="todo-estimate" name="estimate" min="0" max="1440" step="5" value="${$}" />
        </div>
      </div>
      ${a?`<div class="field" style="margin-top:14px">
              <label style="display:flex;align-items:center;justify-content:space-between">
                <span>已完成</span>
                <span class="switch"><input type="checkbox" name="done" ${b?"checked":""} /><i></i></span>
              </label>
            </div>`:""}
    </form>
  `,w=`
    ${a?`<button class="btn danger" data-delete-todo type="button" aria-label="删除待办">${p("trash")}</button>`:""}
    <button class="btn ghost" data-action="close-sheet" type="button">取消</button>
    <button class="btn primary" type="submit" form="todo-form">${a?"保存修改":"添加待办"}</button>
  `;I({title:a?"编辑待办":"新建待办",subtitle:"待办与计时联动，完成后会推进关联计划",body:f,footer:w,onMount:(g,k)=>{let r=g.querySelector("#todo-form");r.querySelectorAll("[data-quad-pick]").forEach((d)=>{d.addEventListener("click",()=>{r.querySelector('input[name="quadrant"]').value=d.dataset.quadPick,r.querySelectorAll("[data-quad-pick]").forEach((M)=>M.classList.toggle("selected",M===d))})}),r.querySelectorAll("[data-cat-pick]").forEach((d)=>{d.addEventListener("click",()=>{r.querySelector('input[name="categoryId"]').value=d.dataset.catPick,r.querySelectorAll("[data-cat-pick]").forEach((M)=>M.classList.toggle("selected",M===d))})}),r.addEventListener("submit",(d)=>{d.preventDefault();let M=r.querySelector("#todo-title").value.trim();if(!M){z("请填写待办内容","note");return}let B={title:M,quadrant:Number(r.querySelector('input[name="quadrant"]').value),categoryId:r.querySelector('input[name="categoryId"]').value,planId:r.querySelector("#todo-plan").value,due:r.querySelector("#todo-due").value,estimateMin:Ds(Number(r.querySelector("#todo-estimate").value)||0,0,1440)},U=a?r.querySelector('input[name="done"]').checked:!1;x.commit(()=>{if(s)Object.assign(s,B,{done:U,completedAt:U?s.completedAt||new Date().toISOString():null});else t.todos.push({id:j("todo"),...B,done:!1,createdAt:new Date().toISOString(),completedAt:null})}),k(),z(a?"待办已更新":"待办已添加","check-square")});let e=g.querySelector("[data-delete-todo]");if(e)e.addEventListener("click",()=>{S({title:"删除这个待办？",message:`「${h(s.title)}」将被永久删除。`,confirmText:"删除待办",danger:!0,onConfirm:()=>{x.commit(()=>{t.todos=t.todos.filter((d)=>d.id!==s.id)}),z("待办已删除","trash")}})})}})}function ks({plan:s=null,parentId:n=""}={}){let t=x.state,a=Boolean(s),i=new Set;if(s){i.add(s.id);let b=!0;while(b){b=!1;for(let f of t.plans)if(f.parentId&&i.has(f.parentId)&&!i.has(f.id))i.add(f.id),b=!0}}let c=s?s.parentId||"":n||"",o=s?.categoryId||t.categories[1]?.id||t.categories[0]?.id,l=s?.targetMin?(s.targetMin/60).toFixed(s.targetMin%60?1:0):"",v=`
    <form id="plan-form" autocomplete="off">
      <div class="field">
        <label for="plan-title">计划名称</label>
        <input class="input" id="plan-title" placeholder="例如：半马训练计划" value="${h(s?.title||"")}" maxlength="80" />
      </div>
      <div class="field">
        <label for="plan-parent">上级计划</label>
        <select class="input" id="plan-parent">
          <option value="">作为顶级计划</option>
          ${Js(t,c,i)}
        </select>
        <div class="field-hint">支持无限层级。子计划可按权重为上级贡献进度。</div>
      </div>
      <div class="field-row">
        <div class="field">
          <label for="plan-weight">权重</label>
          <input class="input" id="plan-weight" type="number" min="1" max="100" step="1" value="${s?.weight||20}" />
        </div>
        <div class="field">
          <label for="plan-target">目标时长（小时）</label>
          <input class="input" id="plan-target" type="number" min="0" step="0.5" placeholder="留空表示不按时间计算" value="${l}" />
        </div>
      </div>
      ${Qs(t,o,"plan")}
      <div class="field">
        <label for="plan-note">备注</label>
        <textarea class="textarea" id="plan-note" placeholder="为什么做这件事？完成的定义是什么？">${h(s?.note||"")}</textarea>
      </div>
    </form>
  `,$=`
    ${a?`<button class="btn danger" data-delete-plan type="button" aria-label="删除计划">${p("trash")}</button>`:""}
    <button class="btn ghost" data-action="close-sheet" type="button">取消</button>
    <button class="btn primary" type="submit" form="plan-form">${a?"保存修改":"创建计划"}</button>
  `;I({title:a?"编辑计划":"新建计划",subtitle:"从年度目标到每日行动，让进度可见",body:v,footer:$,onMount:(b,f)=>{let w=b.querySelector("#plan-form");w.querySelectorAll("[data-cat-pick]").forEach((k)=>{k.addEventListener("click",()=>{w.querySelector('input[name="categoryId"]').value=k.dataset.catPick,w.querySelectorAll("[data-cat-pick]").forEach((r)=>r.classList.toggle("selected",r===k))})}),w.addEventListener("submit",(k)=>{k.preventDefault();let r=w.querySelector("#plan-title").value.trim();if(!r){z("请填写计划名称","note");return}let e=Number(w.querySelector("#plan-target").value),d={title:r,parentId:w.querySelector("#plan-parent").value||null,weight:Ds(Number(w.querySelector("#plan-weight").value)||1,1,100),targetMin:e>0?Math.round(e*60):null,categoryId:w.querySelector('input[name="categoryId"]').value,note:w.querySelector("#plan-note").value.trim()};x.commit(()=>{if(s)Object.assign(s,d);else t.plans.push({id:j("plan"),...d})}),f(),z(a?"计划已更新":"计划已创建","target")});let g=b.querySelector("[data-delete-plan]");if(g)g.addEventListener("click",()=>{let k=t.plans.filter((r)=>r.parentId===s.id);S({title:"删除这个计划？",message:`「${h(s.title)}」将被删除，相关的时间记录与待办会解除关联。${k.length?` ${k.length} 个子计划将上移一级。`:""}`,warn:"删除后无法恢复。",confirmText:"删除计划",danger:!0,onConfirm:()=>{x.commit(()=>{t.plans=t.plans.filter((r)=>r.id!==s.id);for(let r of t.plans)if(r.parentId===s.id)r.parentId=s.parentId||null;for(let r of t.records)if(r.planId===s.id)r.planId="";for(let r of t.todos)if(r.planId===s.id)r.planId=""}),z("计划已删除","trash")}})})}})}function Ws(s){let n=x.state,t=us(n,s);if(!t)return;let a=cs(n,t),i=n.plans.filter((g)=>g.parentId===t.id),c=Ls(n,s),o=Is(n,s,7),l=Math.max(...o.map((g)=>g.minutes),1),v=W(n,t.categoryId),b=n.todos.filter((g)=>g.planId===s).filter((g)=>!g.done).length,f=o.map((g)=>`
      <div class="sp-col">
        <div class="sp-bar ${g.minutes?"":"zero"}" style="height:${g.minutes?Math.max(3,g.minutes/l*100):2}%"></div>
        <span class="sp-lbl">${g.date.getDate()}</span>
      </div>`).join(""),w=i.length?i.map((g)=>{let k=cs(n,g);return`
          <div class="link-row pd-child" data-child="${g.id}" style="cursor:pointer">
            <span class="lr-label" style="display:flex;align-items:center;gap:7px">
              <span style="width:6px;height:6px;border-radius:2px;background:${W(n,g.categoryId).color}"></span>
              ${h(g.title)}
            </span>
            <span class="lr-value">${k}%</span>
          </div>`}).join(""):'<div class="link-row"><span class="lr-label">子计划</span><span class="lr-value">暂无</span></div>';I({title:"计划详情",body:`
      <div class="plan-detail-head">
        <div class="plan-badge" style="--cat:${v.color}">${h(t.title.slice(0,1))}</div>
        <div style="flex:1;min-width:0">
          <h3>${h(t.title)}</h3>
          <p>${h(v.name)} · ${t.targetMin?`目标 ${D(t.targetMin)}`:"不按时间计量"}</p>
        </div>
        <div class="ps-ring" style="width:52px;height:52px">
          <svg viewBox="0 0 60 60">
            <circle cx="30" cy="30" r="25" fill="none" stroke="var(--surface-3)" stroke-width="5"/>
            <circle cx="30" cy="30" r="25" fill="none" stroke="${v.color}" stroke-width="5" stroke-linecap="round"
              pathLength="100" stroke-dasharray="${a} ${100-a}" />
          </svg>
          <span style="font-size:11px">${a}%</span>
        </div>
      </div>
      <div class="detail-grid">
        <div class="detail-box"><div class="db-label">已投入</div><div class="db-value">${D(c)}</div></div>
        <div class="detail-box"><div class="db-label">未完成待办</div><div class="db-value">${b} 项</div></div>
      </div>
      <div class="section-title"><h2>最近 7 天投入</h2><span class="hint">${D(o.reduce((g,k)=>g+k.minutes,0))}</span></div>
      <div class="plan-spark">${f}</div>
      <div class="section-title" style="margin-top:18px"><h2>子计划</h2><span class="hint">${i.length} 个</span></div>
      <div>${w}</div>
      ${t.note?`<div class="section-title" style="margin-top:18px"><h2>备注</h2></div><div class="detail-note">${h(t.note)}</div>`:""}
    `,footer:`
      <button class="btn ghost" data-action="close-sheet" type="button">关闭</button>
      <button class="btn" data-add-child type="button">新增子计划</button>
      <button class="btn primary" data-edit-plan type="button">编辑计划</button>
    `,onMount:(g,k)=>{g.querySelector("[data-edit-plan]").addEventListener("click",()=>{k(),ks({plan:t})}),g.querySelector("[data-add-child]").addEventListener("click",()=>{k(),ks({parentId:t.id})}),g.querySelectorAll("[data-child]").forEach((r)=>{r.addEventListener("click",()=>{k(),Ws(r.dataset.child)})})}})}function Zs({category:s=null}={}){let n=x.state,t=Boolean(s),a=n.records.filter((i)=>i.categoryId===s?.id).length;I({title:t?"编辑分类":"新建分类",subtitle:"为不同的时间投入设置专属颜色",body:`
      <form id="cat-form">
        <div class="field">
          <label for="cat-name">分类名称</label>
          <input class="input" id="cat-name" maxlength="20" placeholder="例如：阅读" value="${h(s?.name||"")}" />
        </div>
        <div class="field">
          <label>颜色</label>
          <input type="hidden" name="color" value="${s?.color||Ps[0]}" />
          <div class="picker" data-color-picker>
            ${Ps.map((i)=>`
              <button type="button" class="picker-option ${i===(s?.color||Ps[0])?"selected":""}" data-color-pick="${i}" style="--cat:${i};padding:0;width:34px;height:34px;justify-content:center">
                <span class="po-dot" style="width:14px;height:14px"></span>
              </button>`).join("")}
          </div>
        </div>
      </form>
    `,footer:`
      ${t?`<button class="btn danger" data-delete-cat type="button">${p("trash")}</button>`:""}
      <button class="btn ghost" data-action="close-sheet" type="button">取消</button>
      <button class="btn primary" type="submit" form="cat-form">${t?"保存":"创建分类"}</button>
    `,onMount:(i,c)=>{let o=i.querySelector("#cat-form");o.querySelectorAll("[data-color-pick]").forEach((v)=>{v.addEventListener("click",()=>{o.querySelector('input[name="color"]').value=v.dataset.colorPick,o.querySelectorAll("[data-color-pick]").forEach(($)=>$.classList.toggle("selected",$===v))})}),o.addEventListener("submit",(v)=>{v.preventDefault();let $=o.querySelector("#cat-name").value.trim();if(!$){z("请填写分类名称","note");return}let b=o.querySelector('input[name="color"]').value;x.commit(()=>{if(s)s.name=$,s.color=b;else n.categories.push({id:j("cat"),name:$,color:b})}),c(),z(t?"分类已更新":"分类已创建","sparkle")});let l=i.querySelector("[data-delete-cat]");if(l)l.addEventListener("click",()=>{if(n.categories.length<=1){z("至少保留一个分类","filter");return}S({title:"删除这个分类？",message:`「${h(s.name)}」下的 ${a} 条记录会移动到「其他」。`,warn:"删除后无法恢复。",confirmText:"删除分类",danger:!0,onConfirm:()=>{x.commit(()=>{let v=n.categories.find(($)=>$.id==="cat_other"&&$.id!==s.id);if(!v)v={id:"cat_other",name:"其他",color:"#8b8b95"},n.categories.push(v);for(let $ of n.records)if($.categoryId===s.id)$.categoryId=v.id;for(let $ of n.todos)if($.categoryId===s.id)$.categoryId=v.id;for(let $ of n.plans)if($.categoryId===s.id)$.categoryId=v.id;n.categories=n.categories.filter(($)=>$.id!==s.id)}),z("分类已删除","trash")}})})}})}function dn(s,n){let t=x.state,a=new Set(s.hiddenCategories||[]),i=`
    <div class="section-title"><h2>显示的分类</h2><button class="link" data-filter-all type="button">全部显示</button></div>
    <div class="filter-list">
      ${t.categories.map((c)=>`
        <label class="filter-item" style="--cat:${c.color}">
          <span class="fi-dot"></span>
          <span class="fi-name">${h(c.name)}</span>
          <input type="checkbox" data-filter-cat="${c.id}" ${a.has(c.id)?"":"checked"} />
        </label>`).join("")}
    </div>
    <div class="setting-row" style="padding-left:0;padding-right:0;margin-top:8px">
      <div class="setting-main">
        <div class="s-name">隐藏短记录</div>
        <div class="s-desc">少于 5 分钟的记录不显示，但会计入统计</div>
      </div>
      <div class="setting-control">
        <span class="switch"><input type="checkbox" data-hide-short ${s.hideShort?"checked":""} /><i></i></span>
      </div>
    </div>
  `;I({title:"筛选时间轴",subtitle:"只看你现在关心的部分",body:i,footer:'<button class="btn primary block" data-action="close-sheet" type="button">完成</button>',onMount:(c)=>{let o=()=>{s.hiddenCategories=t.categories.filter((l)=>!c.querySelector(`[data-filter-cat="${l.id}"]`).checked).map((l)=>l.id),s.hideShort=c.querySelector("[data-hide-short]").checked,n()};c.querySelectorAll("[data-filter-cat]").forEach((l)=>l.addEventListener("change",o)),c.querySelector("[data-hide-short]").addEventListener("change",o),c.querySelector("[data-filter-all]").addEventListener("click",()=>{c.querySelectorAll("[data-filter-cat]").forEach((l)=>l.checked=!0),o()})}})}function Zn(s){if(!s.due)return"";let n=V(s.due),t=new Date,a=Math.round((n-new Date(t.getFullYear(),t.getMonth(),t.getDate()))/86400000),i=a===0?"今天到期":a===1?"明天到期":a===-1?"昨天到期":ls(n);return`<span class="badge ${a<0&&!s.done?"warn":""}">${p("calendar")}${h(i)}</span>`}function Xn(s,n){let t=s.categories.find((i)=>i.id===n.categoryId),a=n.planId?us(s,n.planId):null;return`
    <article class="todo-item ${n.done?"done":""}">
      <button class="check" data-action="toggle-todo" data-id="${n.id}" aria-label="${n.done?"标记未完成":"标记完成"}">${p("check")}</button>
      <div class="ti-body" data-action="open-todo" data-id="${n.id}">
        <div class="ti-title">${h(n.title)}</div>
        <div class="ti-meta">
          ${t?`<span class="badge" style="color:${t.color};background:color-mix(in srgb, ${t.color} 12%, transparent)"><span class="dot" style="width:5px;height:5px;border-radius:50%;background:${t.color}"></span>${h(t.name)}</span>`:""}
          ${a?`<span class="badge soft" title="${h(a.title)}">${p("target")}${h(a.title)}</span>`:""}
          ${n.done?"":Zn(n)}
          ${n.estimateMin?`<span class="badge">${p("clock")}${D(n.estimateMin)}</span>`:""}
        </div>
      </div>
      <div class="ti-actions">
        <button class="btn-icon" data-action="open-todo" data-id="${n.id}" aria-label="编辑待办">${p("pencil")}</button>
      </div>
    </article>`}function $n(s,n){let t=vs(s),a=n.todoFilter||"open",c=[...s.todos.filter((l)=>a==="all"?!0:a==="done"?l.done:!l.done)].sort((l,v)=>{if(l.done!==v.done)return l.done?1:-1;let $=l.due||"9999-12-31",b=v.due||"9999-12-31";if($!==b)return $.localeCompare(b);return(l.createdAt||"").localeCompare(v.createdAt||"")}),o=Ys.map((l)=>{let v=c.filter((b)=>b.quadrant===l.id),$=s.todos.filter((b)=>b.quadrant===l.id&&!b.done).length;return`
      <section class="quad" style="--quad:${l.color}">
        <header class="quad-head">
          <span class="quad-dot"></span>
          <h3>${l.name}</h3>
          <span class="quad-count">${$} 待办</span>
          <button class="quad-add" data-action="new-todo" data-quadrant="${l.id}" aria-label="在此象限添加待办">${p("plus")}</button>
        </header>
        <div class="quad-body">
          ${v.length?v.map((b)=>Xn(s,b)).join(""):'<div class="todo-empty">这个象限暂时是空的</div>'}
        </div>
      </section>`}).join("");return`
    <header class="page-head">
      <div>
        <div class="eyebrow">Priority</div>
        <h1>待办</h1>
        <div class="head-sub">用四象限想清楚：先做哪件事</div>
      </div>
      <div class="head-actions">
        <button class="icon-btn accent" data-action="new-todo" aria-label="新建待办">${p("plus")}</button>
      </div>
    </header>

    <section class="card pad">
      <div class="todo-topline">
        <div class="todo-progress">
          <div class="tp-bar"><i style="width:${t.progress*100}%"></i></div>
          <span class="tp-text">${t.done} / ${t.total} 已完成</span>
        </div>
        <div class="chips">
          <button class="chip ${a==="open"?"active":""}" data-action="todo-filter" data-filter="open">进行中 ${t.open}</button>
          <button class="chip ${a==="all"?"active":""}" data-action="todo-filter" data-filter="all">全部 ${t.total}</button>
          <button class="chip ${a==="done"?"active":""}" data-action="todo-filter" data-filter="done">已完成 ${t.done}</button>
        </div>
      </div>
    </section>

    <div class="quad-grid">${o}</div>

    <section class="card pad" style="display:flex;gap:12px;align-items:flex-start">
      <span class="setting-icon" style="background:var(--accent-soft);color:var(--accent)">${p("sparkle")}</span>
      <div>
        <div style="font-size:12px;font-weight:600;margin-bottom:3px">待办不是清单，是注意力的安排</div>
        <div style="font-size:10.5px;color:var(--muted);line-height:1.65">
          完成关联计划的待办，会按预计时长推进计划进度；在时间轴记录真实投入，也会同步计入。
        </div>
      </div>
    </section>
  `}function Hn(s,n,t){let a=qs(s,n);return s.records.reduce((i,c)=>{if(!a.has(c.planId))return i;return i+R(new Date(c.start),Y(c,t))},0)}function gn(s,n,t,a,i,c){let o=s.plans.filter((g)=>g.parentId===t.id),l=n.planExpanded.has(t.id),v=cs(s,t,c,i),$=W(s,t.categoryId),b=Hn(s,t.id,c),f=t.targetMin,w=f?`${D(b)} / ${D(f)}`:`${D(b)}`;return`
    <div class="plan-row ${a>0?"is-child":""}" data-action="open-plan-detail" data-id="${t.id}" style="padding-left:calc(12px + ${a} * 17px);--depth:${a}">
      <button class="plan-toggle ${o.length?"":"leaf"} ${l?"":"collapsed"}" data-action="toggle-plan" data-id="${t.id}" aria-label="${l?"收起":"展开"}">
        ${p("chevron-down")}
      </button>
      <span class="plan-badge" style="--cat:${$.color}">${h(t.title.slice(0,1))}</span>
      <div class="plan-main">
        <div class="plan-line">
          <span class="plan-name">${h(t.title)}</span>
          <span class="plan-pct">${v}%</span>
        </div>
        <div class="plan-bar" style="--cat:${$.color}"><i style="width:${v}%"></i></div>
      </div>
      <div class="plan-side">
        <span class="plan-time">${w}</span>
        <button class="btn-icon" data-action="new-plan" data-parent="${t.id}" aria-label="新增子计划" title="新增子计划">${p("plus")}</button>
      </div>
    </div>
    ${o.length&&l?o.map((g)=>gn(s,n,g,a+1,i,c)).join(""):""}`}function pn(s,n){let t=new Date,a=Bs(s),i=new Map,c=Ts(s,t),o=Number(s.settings.weekStart)||1,l=ts(t,o),v=new Date(l.getFullYear(),l.getMonth(),l.getDate()+7),$=s.records.reduce((w,g)=>{if(!g.planId)return w;return w+is(g,l,v,t)},0),b=a[0],f=a.map((w)=>gn(s,n,w,0,i,t)).join("");return`
    <header class="page-head">
      <div>
        <div class="eyebrow">Direction</div>
        <h1>计划</h1>
        <div class="head-sub">从年度目标拆到每天的行动</div>
      </div>
      <div class="head-actions">
        <button class="icon-btn accent" data-action="new-plan" aria-label="新建计划">${p("plus")}</button>
      </div>
    </header>

    <section class="plan-summary">
      <div class="ps-top">
        <div>
          <div class="ps-label">YEARLY FOCUS</div>
          <div class="ps-title">${h(b?.title||"还没有顶级计划")}</div>
        </div>
        <div class="ps-ring">
          <svg viewBox="0 0 60 60">
            <circle cx="30" cy="30" r="25" fill="none" stroke="var(--surface-3)" stroke-width="5"/>
            <circle cx="30" cy="30" r="25" fill="none" stroke="var(--accent)" stroke-width="5" stroke-linecap="round" pathLength="100" stroke-dasharray="${c} ${100-c}"/>
          </svg>
          <span>${c}%</span>
        </div>
      </div>
      <div class="ps-meta">
        <div class="pm"><b>${D($)}</b><span>本周投入</span></div>
        <div class="pm"><b>${s.plans.length}</b><span>个计划</span></div>
        <div class="pm"><b>${s.todos.filter((w)=>w.planId&&!w.done).length}</b><span>关联待办</span></div>
      </div>
    </section>

    ${a.length?`<section class="card" style="overflow:hidden">
            <div class="section-title" style="padding:14px 15px;margin:0;border-bottom:1px solid var(--line)">
              <h2>计划树</h2>
              <span class="hint">点击查看投入与子计划</span>
            </div>
            <div class="plan-tree">${f}</div>
          </section>`:`<div class="empty">
            <div class="empty-icon">${p("target")}</div>
            <strong>还没有计划</strong>
            <span>先写下一个年度目标，再把它拆成可以行动的小计划。</span>
            <button class="btn primary sm" data-action="new-plan">${p("plus")}创建计划</button>
          </div>`}

    <section class="card pad" style="display:flex;gap:12px;align-items:flex-start">
      <span class="setting-icon" style="background:var(--accent-soft);color:var(--accent)">${p("target")}</span>
      <div>
        <div style="font-size:12px;font-weight:600;margin-bottom:3px">让目标落到时间上</div>
        <div style="font-size:10.5px;color:var(--muted);line-height:1.65">
          每个计划都可以关联时间记录与待办。子计划按权重贡献上级进度，真实投入会让进度条自己往前走。
        </div>
      </div>
    </section>
  `}var Fn=[{id:"amber",color:"#f5c451",name:"琥珀"},{id:"azure",color:"#5b9cff",name:"天青"},{id:"violet",color:"#a78bfa",name:"暮紫"},{id:"mint",color:"#34d399",name:"薄荷"},{id:"rose",color:"#fb7185",name:"玫瑰"}];function un(s){let n=sn(s),t=vs(s),a=Math.max(1,Math.round(JSON.stringify(s).length/1024)),i=s.settings.theme||"dark";return`
    <header class="page-head">
      <div>
        <div class="eyebrow">Preferences</div>
        <h1>设置</h1>
        <div class="head-sub">把知时调成适合你的样子</div>
      </div>
    </header>

    <div class="settings-stack">
      <section class="settings-group card">
        <div class="settings-group-head">外观</div>
        <div class="setting-row">
          <span class="setting-icon">${p("moon")}</span>
          <div class="setting-main">
            <div class="s-name">主题</div>
            <div class="s-desc">深色更适合夜间复盘</div>
          </div>
          <div class="setting-control theme-dots">
            <button class="theme-dot ${i==="dark"?"active":""}" data-action="set-theme" data-theme-value="dark" aria-label="深色">${p("moon")}</button>
            <button class="theme-dot ${i==="light"?"active":""}" data-action="set-theme" data-theme-value="light" aria-label="浅色">${p("sun")}</button>
            <button class="theme-dot ${i==="system"?"active":""}" data-action="set-theme" data-theme-value="system" aria-label="跟随系统">${p("bolt")}</button>
          </div>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${p("sparkle")}</span>
          <div class="setting-main">
            <div class="s-name">强调色</div>
            <div class="s-desc">按钮、进度与高亮的主色调</div>
          </div>
          <div class="setting-control">
            <div class="swatches">
              ${Fn.map((c)=>`<button class="swatch ${s.settings.accent===c.id?"active":""}" style="background:${c.color}" data-action="set-accent" data-accent-value="${c.id}" aria-label="${c.name}" title="${c.name}"></button>`).join("")}
            </div>
          </div>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">时间</div>
        <div class="setting-row">
          <span class="setting-icon">${p("calendar")}</span>
          <div class="setting-main">
            <div class="s-name">每周起始日</div>
            <div class="s-desc">影响周视图与本周统计</div>
          </div>
          <div class="setting-control">
            <select class="select" data-setting="weekStart">
              <option value="1" ${Number(s.settings.weekStart)===1?"selected":""}>周一</option>
              <option value="0" ${Number(s.settings.weekStart)===0?"selected":""}>周日</option>
            </select>
          </div>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${p("clock")}</span>
          <div class="setting-main">
            <div class="s-name">每日起始时</div>
            <div class="s-desc">日视图与「今天」从几点开始</div>
          </div>
          <div class="setting-control">
            <select class="select" data-setting="dayStart">
              ${[0,1,2,3,4,5,6].map((c)=>`<option value="${c}" ${Number(s.settings.dayStart)===c?"selected":""}>${String(c).padStart(2,"0")}:00</option>`).join("")}
            </select>
          </div>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">分类</div>
        <div class="cat-manage">
          ${s.categories.map((c)=>`
            <div class="cat-manage-row">
              <span class="cat-avatar" style="--cat:${c.color}">${h(c.name.slice(0,1))}</span>
              <span class="cm-name">${h(c.name)}</span>
              <span class="cm-count">${n.get(c.id)||0} 条记录</span>
              <button class="btn-icon" data-action="edit-category" data-id="${c.id}" aria-label="编辑分类">${p("pencil")}</button>
            </div>`).join("")}
        </div>
        <div class="setting-row">
          <div class="setting-main">
            <div class="s-desc">分类是统计与时间轴的颜色语言。</div>
          </div>
          <button class="btn sm ghost" data-action="new-category">${p("plus")}新建分类</button>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">数据</div>
        <div class="setting-row">
          <span class="setting-icon">${p("download")}</span>
          <div class="setting-main">
            <div class="s-name">导出数据</div>
            <div class="s-desc">包含记录、待办、计划与设置，约 ${a} KB</div>
          </div>
          <button class="btn sm ghost" data-action="export-data">导出</button>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${p("upload")}</span>
          <div class="setting-main">
            <div class="s-name">导入数据</div>
            <div class="s-desc">从知时导出的 JSON 文件恢复</div>
          </div>
          <button class="btn sm ghost" data-action="import-data">导入</button>
        </div>
        <div class="setting-row">
          <span class="setting-icon" style="background:var(--danger-soft);color:var(--danger)">${p("history")}</span>
          <div class="setting-main">
            <div class="s-name">重置示例数据</div>
            <div class="s-desc">清空当前内容，恢复到 14 天的演示数据</div>
          </div>
          <button class="btn sm danger" data-action="reset-demo">重置</button>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">同步</div>
        <div class="setting-row">
          <span class="setting-icon" style="background:var(--ok-soft);color:var(--ok)">${p("sync")}</span>
          <div class="setting-main">
            <div class="s-name">本地实时同步</div>
            <div class="s-desc">打开多个标签页时，增删改会通过 BroadcastChannel 即时同步。数据保存在本浏览器，不上传服务器。</div>
          </div>
          <div class="setting-control">
            <span class="sync-pill"><span class="sync-dot"></span>已同步</span>
          </div>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${p("layer")}</span>
          <div class="setting-main">
            <div class="s-name">当前版本</div>
            <div class="s-desc">修订号 ${s.rev} · ${t.done}/${t.total} 个待办已完成</div>
          </div>
          <span class="badge">v2</span>
        </div>
      </section>

      <section class="settings-group card">
        <div class="settings-group-head">关于</div>
        <div class="setting-row">
          <span class="setting-icon" style="background:var(--accent-soft);color:var(--accent)">${p("clock")}</span>
          <div class="setting-main">
            <div class="s-name">知时 · 时间记录 Web 复刻版</div>
            <div class="s-desc">记录时间，看见成长。支持时间重叠、待办与计时联动、层级计划与统计复盘。</div>
          </div>
          <span class="badge soft">v1.0</span>
        </div>
        <div class="setting-row">
          <span class="setting-icon">${p("note")}</span>
          <div class="setting-main">
            <div class="s-name">关于这个复刻</div>
            <div class="s-desc">灵感来自「知时 · 时间记录」App，本作为独立实现的 Web 学习复刻，与原作者无关。数据仅保存在你的浏览器中。</div>
          </div>
        </div>
      </section>

      <div class="settings-foot">
        <b>知时</b> · 把时间还给自己<br/>
        Local-first · 无账号 · 无广告
      </div>
    </div>
  `}var Fs=[{id:"timeline",label:"时间",icon:"clock"},{id:"stats",label:"统计",icon:"pie"},{id:"todos",label:"待办",icon:"check-square"},{id:"plans",label:"计划",icon:"target"},{id:"settings",label:"设置",icon:"sliders"}],u={view:"timeline",selectedDate:q(new Date),timelineMode:"block",statsPeriod:"today",statsMetric:"duration",statsOffset:0,todoFilter:"open",planExpanded:new Set(x.state.plans.filter((s)=>!s.parentId).map((s)=>s.id)),hiddenCategories:[],hideShort:!1,dayScrollKey:null,dayScrollTop:null,weekScrollLeft:0};function Cn(){let s=x.state.settings.theme||"dark";if(s==="system")return window.matchMedia("(prefers-color-scheme: light)").matches?"light":"dark";return s}function xs(){let s=Cn();document.documentElement.dataset.theme=s,document.documentElement.dataset.accent=x.state.settings.accent||"amber";let n=document.querySelector('meta[name="theme-color"]');if(n)n.setAttribute("content",s==="light"?"#f2f2f0":"#09090c")}window.matchMedia("(prefers-color-scheme: light)").addEventListener("change",()=>{if(x.state.settings.theme==="system")xs()});function Gn(){let s=x.state,n=new Date,t=es(s,n,Number(s.settings.dayStart)||0,n),a=s.records.find((o)=>!o.end),i=vs(s).open,c=X("#sidebar");if(!c)return;c.innerHTML=`
    <div class="brand">
      <span class="brand-mark">${p("clock")}</span>
      <div>
        <div class="brand-name">知时</div>
        <div class="brand-sub">TIME LEDGER</div>
      </div>
    </div>
    <nav style="display:flex;flex-direction:column;gap:4px">
      ${Fs.map((o)=>`
        <button class="nav-item ${u.view===o.id?"active":""}" data-action="nav" data-view="${o.id}">
          ${p(o.icon)}
          <span>${o.label}</span>
          ${o.id==="todos"&&i?`<span class="nav-count">${i}</span>`:""}
        </button>`).join("")}
    </nav>
    <div class="sidebar-spacer"></div>
    <div class="sidebar-card">
      <span class="sc-label">TODAY · ${n.getMonth()+1}/${n.getDate()}</span>
      <span class="sc-value">${D(t)} <small>已记录</small></span>
      <div class="sc-run">
        ${a?`<span class="sync-dot" style="background:var(--accent);box-shadow:0 0 0 3px var(--accent-soft)"></span>
               <span>${h(W(s,a.categoryId).name)} · </span>
               <span data-live-pill data-start="${a.start}">${T(Math.max(1,Math.floor((n-new Date(a.start))/1000)))}</span>`:'<span class="sync-dot" style="background:var(--faint);box-shadow:none"></span><span>没有进行中的计时</span>'}
      </div>
    </div>
    <div class="sidebar-foot">
      <span class="sync-pill"><span class="sync-dot"></span>已同步</span>
      <span>v1.0</span>
    </div>
  `}function Kn(){let s=X("#mobile-topbar");if(!s)return;s.innerHTML=`
    <div class="wordmark">
      <span class="wordmark-mark">${p("clock")}</span>
      <div>
        <div class="wordmark-text">知时</div>
        <div class="wordmark-sub">TIME LEDGER</div>
      </div>
    </div>
    <div class="topbar-actions">
      <span class="sync-pill"><span class="sync-dot"></span>已同步</span>
      <button class="icon-btn ${u.view==="settings"?"accent":""}" data-action="nav" data-view="settings" aria-label="设置">${p("sliders")}</button>
    </div>
  `}function On(){let s=X("#tabbar");if(!s)return;let n=Fs.filter((t)=>t.id!=="settings");s.innerHTML=n.map((t)=>`
      <button class="tab ${u.view===t.id?"active":""}" data-action="nav" data-view="${t.id}">
        ${p(t.icon)}
        <span>${t.label}</span>
      </button>`).join("")}function Vn(){let s=x.state;switch(u.view){case"stats":return on(s,u);case"todos":return $n(s,u);case"plans":return pn(s,u);case"settings":return un(s);default:return an(s,u)}}function P({scrollTop:s=!1}={}){xs();let n=document.querySelector("[data-day-scroll]");if(n)u.dayScrollTop=n.scrollTop;let t=document.querySelector("[data-week-scroll]");if(t)u.weekScrollLeft=t.scrollLeft;let a=X("#view");a.innerHTML=Vn(),a.classList.remove("enter"),a.offsetWidth,a.classList.add("enter"),Gn(),Kn(),On();let i=X("#fab-wrap");if(i){if(i.hidden=u.view==="settings",u.view==="settings")y()}let c=a.querySelector("[data-day-scroll]");if(c){let l=`${L(u.selectedDate)}|${x.state.settings.dayStart}`;if(u.dayScrollKey!==l){let v=Number(x.state.settings.dayStart)||0,$=new Date,b=($-new Date($.getFullYear(),$.getMonth(),$.getDate(),v))/60000;c.scrollTop=H(u.selectedDate)?Math.max(0,b/60*54-150):432,u.dayScrollKey=l,u.dayScrollTop=c.scrollTop}else if(u.dayScrollTop!=null)c.scrollTop=u.dayScrollTop}let o=a.querySelector("[data-week-scroll]");if(o)o.scrollLeft=u.weekScrollLeft||0;if(s)window.scrollTo({top:0,behavior:"instant"})}function Hs(s){if(s!=="settings"&&!Fs.some((t)=>t.id===s))return;let n=u.view!==s;u.view=s,y(),P({scrollTop:n})}function y(){let s=X("#fab-menu"),n=X("#fab");if(s)s.hidden=!0;if(n)n.setAttribute("aria-expanded","false")}function An(){let s=X("#fab-menu"),n=X("#fab");if(!s||!n)return;let t=s.hidden;s.hidden=!t,n.setAttribute("aria-expanded",String(t))}function En(){let s=X("#fab-menu");if(!s)return;s.innerHTML=`
    <button data-action="quick-start">
      <span class="fm-icon">${p("play")}</span>
      <span><span>开始计时</span><br/><span class="fm-desc">立刻记录当下这一刻</span></span>
    </button>
    <button data-action="quick-record">
      <span class="fm-icon">${p("clock")}</span>
      <span><span>补记时间</span><br/><span class="fm-desc">记录一段已经发生的时间</span></span>
    </button>
    <button data-action="quick-todo">
      <span class="fm-icon">${p("check-square")}</span>
      <span><span>新建待办</span><br/><span class="fm-desc">把接下来要做的事写下来</span></span>
    </button>
  `}function Rn(s){let n=W(x.state,s),t=new Date;x.commit(()=>{for(let a of x.state.records)if(!a.end){let i=new Date(a.start);a.end=new Date(Math.max(t.getTime(),i.getTime()+60000)).toISOString()}x.state.records.push({id:`rec_${Date.now().toString(36)}${Math.random().toString(36).slice(2,6)}`,title:n.name==="主业"?"主业 · 专注":n.name,categoryId:s,start:t.toISOString(),end:null,note:"",planId:""})}),u.selectedDate=q(t),u.dayScrollKey=null,z(`开始计时 · ${n.name}`,"play")}function rn(s){let n=s.dataset.id;if(n){let c=x.state.records.find((o)=>o.id===n);if(c){bs({record:c});return}}let t=new Date,a,i;if(s.dataset.minutes!=null)a=_s(u.selectedDate,Number(s.dataset.minutes)),i=os(a,60);else if(H(u.selectedDate))i=t,a=new Date(t.getTime()-1800000);else a=_s(u.selectedDate,540),i=os(a,60);bs({defaults:{start:a,end:i}})}function Tn(s){let n=x.state.todos.find((a)=>a.id===s);if(!n)return;let t=!n.done;x.commit(()=>{n.done=t,n.completedAt=t?new Date().toISOString():null}),z(t?n.planId?"已完成，计划进度已更新":"已完成":"已移回进行中",t?"check":"history")}var hn={nav:(s)=>Hs(s.dataset.view),today:()=>{if(u.selectedDate=q(new Date),u.dayScrollKey=null,u.view!=="timeline")Hs("timeline");else P()},"prev-week":()=>{u.selectedDate=_(u.selectedDate,-7),u.dayScrollKey=null,P()},"next-week":()=>{u.selectedDate=_(u.selectedDate,7),u.dayScrollKey=null,P()},"pick-date":(s)=>{u.selectedDate=V(s.dataset.date),u.dayScrollKey=null,P()},"week-day":(s)=>{u.selectedDate=V(s.dataset.date),u.timelineMode="day",u.dayScrollKey=null,P()},"jump-date":()=>{let s=document.querySelector("[data-date-jump]");if(!s)return;if(typeof s.showPicker==="function")try{s.showPicker()}catch{s.click()}else s.click()},"new-record-at":(s)=>{let n=Number(x.state.settings.dayStart)||0,t=u.selectedDate,a=new Date(t.getFullYear(),t.getMonth(),t.getDate(),n,0,0,0),i=os(a,Number(s.dataset.minutes));bs({defaults:{start:i,end:os(i,60)}})},"open-record":(s)=>rn(s),"quick-cat":(s)=>Rn(s.dataset.id),"stop-record":(s)=>{let n=x.state.records.find((i)=>i.id===s.dataset.id);if(!n)return;let t=new Date,a=new Date(n.start);x.commit(()=>{n.end=new Date(Math.max(t.getTime(),a.getTime()+60000)).toISOString()}),z(`已记录 ${D((new Date(n.end)-a)/60000)}`,"check")},"tl-mode":(s)=>{u.timelineMode=s.dataset.mode,u.dayScrollKey=null,P()},"open-filter":()=>dn(u,()=>P()),"stats-period":(s)=>{u.statsPeriod=s.dataset.period,u.statsOffset=0,P()},"stats-offset":(s)=>{let n=Number(s.dataset.delta),t=Math.min(0,(u.statsOffset||0)+n);if(t===u.statsOffset)return;u.statsOffset=t,P()},"stats-metric":(s)=>{u.statsMetric=s.dataset.metric,P()},"todo-filter":(s)=>{u.todoFilter=s.dataset.filter,P()},"toggle-todo":(s)=>Tn(s.dataset.id),"open-todo":(s)=>{let n=s.dataset.id,t=n?x.state.todos.find((a)=>a.id===n):null;ms({todo:t,defaults:{quadrant:Number(s.dataset.quadrant)||1}})},"new-todo":(s)=>ms({defaults:{quadrant:Number(s.dataset.quadrant)||1}}),"new-plan":(s)=>ks({parentId:s.dataset.parent||""}),"open-plan-detail":(s)=>Ws(s.dataset.id),"toggle-plan":(s)=>{let n=s.dataset.id;if(u.planExpanded.has(n))u.planExpanded.delete(n);else u.planExpanded.add(n);P()},"new-category":()=>Zs({}),"edit-category":(s)=>{let n=x.state.categories.find((t)=>t.id===s.dataset.id);if(n)Zs({category:n})},"set-theme":(s)=>{x.commit(()=>{x.state.settings.theme=s.dataset.themeValue}),xs()},"set-accent":(s)=>{x.commit(()=>{x.state.settings.accent=s.dataset.accentValue}),xs()},"export-data":()=>{Gs(`zhishi-${L(new Date)}.json`,x.exportData()),z("数据已导出","download")},"import-data":()=>{S({title:"导入数据？",message:"当前的本机数据会被导入文件覆盖。建议先导出一份备份。",warn:"此操作不会合并，而是整体替换。",confirmText:"选择文件",onConfirm:()=>document.getElementById("import-file")?.click()})},"reset-demo":()=>{S({title:"重置为示例数据？",message:"当前所有时间记录、待办与计划都会被清空，并恢复到演示数据。",warn:"此操作无法撤销。建议先导出一份数据备份。",confirmText:"重置数据",danger:!0,onConfirm:()=>{G(),x.resetDemo(),u.selectedDate=q(new Date),u.dayScrollKey=null,u.planExpanded=new Set(x.state.plans.filter((s)=>!s.parentId).map((s)=>s.id)),P(),z("已重置为示例数据","history")}})},"close-sheet":()=>G(),"toggle-fab":()=>An(),"quick-start":()=>{y();let s=x.state.categories.find((n)=>n.name==="主业")||x.state.categories[0];bs({defaults:{start:new Date,running:!0,categoryId:s?.id,title:"专注"}})},"quick-record":()=>{y(),rn({dataset:{}})},"quick-todo":()=>{y(),ms({})}};document.addEventListener("click",(s)=>{if(!s.target.closest(".fab-wrap"))y();let n=s.target.closest("[data-action]");if(!n)return;let t=hn[n.dataset.action];if(!t)return;if(n.tagName==="BUTTON"&&n.type==="submit"&&n.form)return;s.preventDefault(),t(n)});document.addEventListener("keydown",(s)=>{if(s.key==="Escape")y();if(s.key!=="Enter")return;let n=document.activeElement;if(n&&n.matches("[data-action][tabindex]"))s.preventDefault(),hn[n.dataset.action]?.(n)});document.addEventListener("change",(s)=>{let n=s.target;if(n.matches("[data-setting]")){let t=n.dataset.setting,a=t==="weekStart"||t==="dayStart"?Number(n.value):n.value;x.commit(()=>{x.state.settings[t]=a}),P();return}if(n.matches("[data-date-jump]")){if(!n.value)return;u.selectedDate=V(n.value),u.dayScrollKey=null,P()}});var Xs=document.getElementById("import-file");Xs?.addEventListener("change",async()=>{let s=Xs.files?.[0];if(!s)return;try{let n=await Ks(s),t=JSON.parse(n);G(),x.importData(t),u.selectedDate=q(new Date),u.dayScrollKey=null,u.planExpanded=new Set(x.state.plans.filter((a)=>!a.parentId).map((a)=>a.id)),z("数据已导入","upload")}catch(n){z(`导入失败：${n.message||"文件格式不正确"}`,"close")}finally{Xs.value=""}});function In(){let s=Date.now();document.querySelectorAll("[data-live-dur]").forEach((n)=>{let t=Math.max(1,Math.floor((s-new Date(n.dataset.start).getTime())/1000));n.textContent=n.classList.contains("rf-dur")?`计时 ${T(t)}`:T(t)}),document.querySelectorAll("[data-live-pill]").forEach((n)=>{let t=Math.max(1,Math.floor((s-new Date(n.dataset.start).getTime())/1000));n.textContent=T(t)})}window.ZhishiBack=function(){if(ln())return G(),!0;let s=X("#fab-menu");if(s&&!s.hidden)return y(),!0;if(u.view!=="timeline")return Hs("timeline"),!0;return!1};x.subscribe(()=>P());window.addEventListener("zhishi:remote-sync",()=>{z("已同步其他标签页的改动","sync")});window.addEventListener("beforeunload",()=>{let s=document.querySelector("[data-day-scroll]");if(s)u.dayScrollTop=s.scrollTop});En();xs();P();setInterval(In,1000);})();
