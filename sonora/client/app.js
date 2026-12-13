const API_BASE = 'http://localhost:8080/api';
let tracks=[], playlists=[], currentIndex=-1, isPlaying=false, progressTimer=null;
const $=id=>document.getElementById(id);
const fallback=[
{id:'s1',title:'Midnight City',artist:'M83',album:"Hurry Up, We're Dreaming",artwork:'https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=600',durationSeconds:244},
{id:'s2',title:'Sunset Lover',artist:'Petit Biscuit',album:'Presence',artwork:'https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=600',durationSeconds:210},
{id:'s3',title:'Intro',artist:'The xx',album:'xx',artwork:'https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=600',durationSeconds:126},
{id:'s4',title:'A Moment Apart',artist:'ODESZA',album:'A Moment Apart',artwork:'https://images.unsplash.com/photo-1470252649378-9c29740c9fa8?w=600',durationSeconds:238},
{id:'s5',title:'Awake',artist:'Tycho',album:'Awake',artwork:'https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=600',durationSeconds:296}
];
async function api(path,options={}){const r=await fetch(API_BASE+path,{...options,headers:{'Content-Type':'application/json',...(options.headers||{})}});if(!r.ok){let e={};try{e=await r.json()}catch{}throw new Error(e.error||`API ${r.status}`)}return r.status===204?null:r.json()}
function toast(msg){$('toast').textContent=msg;$('toast').classList.add('show');setTimeout(()=>$('toast').classList.remove('show'),2200)}
function fmt(n){return `${Math.floor(n/60)}:${String(n%60).padStart(2,'0')}`}
async function init(){try{tracks=await api('/songs');$('api-status').textContent='Connected';}catch{tracks=fallback;$('api-status').textContent='Offline demo mode';toast('API unavailable — showing sample catalog');}renderTracks(tracks);loadPlaylists();$('track-count').textContent=`${tracks.length} TRACKS`;}
function renderTracks(list){$('track-grid').innerHTML=list.map((t)=>`<article class="track-card"><img class="cover" src="${safe(t.artwork)}" alt="" onerror="this.style.opacity=.35"><div class="track-info"><strong>${esc(t.title)}</strong><small>${esc(t.artist)}</small><div class="track-actions"><button onclick="playTrack('${t.id}')">▶ Play</button><button class="add" onclick="addToPlaylist('${t.id}')">＋ Add</button></div></div></article>`).join('')||'<p class="muted">No tracks found.</p>';}
function esc(s=''){return String(s).replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]))}
function safe(s=''){return esc(s)}
async function loadPlaylists(){try{playlists=await api('/playlists');}catch{playlists=[]}renderPlaylists()}
function renderPlaylists(){$('playlist-list').innerHTML=playlists.map(p=>`<div class="playlist-chip">▧ ${esc(p.name)} <small> · ${p.songIds.length} tracks</small></div>`).join('')||'<span class="muted">Create your first playlist.</span>'}
function current(){return tracks[currentIndex]}
async function playTrack(id){currentIndex=tracks.findIndex(t=>t.id===id);if(currentIndex<0)return;isPlaying=true;updatePlayer();try{await api('/events/listen',{method:'POST',body:JSON.stringify({songId:id,userId:'demo-listener',durationSeconds:current().durationSeconds})})}catch{}startProgress();toast('Listening event recorded when API is online');}
function updatePlayer(){const t=current();if(!t)return;$('now-title').textContent=t.title;$('now-artist').textContent=t.artist;$('mini-cover').textContent='♪';$('play').textContent=isPlaying?'Ⅱ':'▶';$('duration').textContent=fmt(t.durationSeconds);$('progress').max=t.durationSeconds;$('progress').value=0;$('elapsed').textContent='0:00';}
function startProgress(){clearInterval(progressTimer);progressTimer=setInterval(()=>{if(!isPlaying||!current())return;let v=Number($('progress').value)+1;if(v>=current().durationSeconds){nextTrack();return}$('progress').value=v;$('elapsed').textContent=fmt(v)},1000)}
function nextTrack(){if(!tracks.length)return;currentIndex=(currentIndex+1)%tracks.length;playTrack(current().id)}
function prevTrack(){if(!tracks.length)return;currentIndex=(currentIndex-1+tracks.length)%tracks.length;playTrack(current().id)}
$('play').onclick=()=>{if(!current()){if(tracks[0])playTrack(tracks[0].id);return}isPlaying=!isPlaying;$('play').textContent=isPlaying?'Ⅱ':'▶';if(isPlaying)startProgress();else clearInterval(progressTimer)};
$('next').onclick=nextTrack;$('prev').onclick=prevTrack;
$('progress').oninput=e=>{$('elapsed').textContent=fmt(Number(e.target.value))};
$('volume').oninput=e=>toast(`Volume ${e.target.value}%`);
$('search').oninput=e=>{const q=e.target.value.toLowerCase();renderTracks(tracks.filter(t=>(t.title+' '+t.artist).toLowerCase().includes(q)))};
$('explore-btn').onclick=()=>$('track-grid').scrollIntoView({behavior:'smooth'});
$('create-playlist').onclick=async()=>{const name=prompt('Playlist name?');if(!name?.trim())return;try{const p=await api('/playlists',{method:'POST',body:JSON.stringify({name:name.trim()})});playlists.push(p);renderPlaylists();toast('Playlist created')}catch(e){toast(e.message)}};
async function addToPlaylist(songId){if(!playlists.length){toast('Create a playlist first');return}const p=playlists[0];try{await api(`/playlists/${p.id}/songs/${songId}`,{method:'POST'});await loadPlaylists();toast(`Added to ${p.name}`)}catch(e){toast(e.message)}}
if('serviceWorker' in navigator)window.addEventListener('load',()=>navigator.serviceWorker.register('./sw.js').catch(()=>{}));
init();
