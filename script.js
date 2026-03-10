/* ==============================================
   SQUADUP — script.js
   ================================================
   CO3: JavaScript Programming Essentials
        - Variables (let, const)
        - Functions (named functions, arrow functions)
        - Arrays and Objects
        - Conditionals (if/else)
        - Template literals
        - setTimeout (async behavior)
        - Math.random(), Math.floor()

   CO4: JavaScript Interactivity & DOM
        - document.getElementById()
        - document.querySelector() / querySelectorAll()
        - classList.add(), .remove(), .toggle()
        - createElement(), appendChild()
        - Event listeners (onclick, onkeydown)
        - DOM manipulation (textContent, innerHTML, style)
        - scrollTop (scroll control)
   ============================================== */

/* -----------------------------------------------
   CO3: Object — Chat user data store
   CO4: DOM — Used to update chat header dynamically
----------------------------------------------- */
const chatData = {
  NightXero:  { avatar: 'NX', bg: 'linear-gradient(135deg,#7c3aed,#4f46e5)', status: '🟢 Online · Diamond III Valorant' },
  VortexXD:   { avatar: 'VX', bg: 'linear-gradient(135deg,#10b981,#059669)', status: '🎮 Playing Apex Legends' },
  ShadowKill: { avatar: 'SK', bg: 'linear-gradient(135deg,#f43f5e,#e11d48)', status: '🟢 Online · Platinum CS2' },
  ArcticAce:  { avatar: 'AX', bg: 'linear-gradient(135deg,#0ea5e9,#0284c7)', status: '🟢 Online · Gold Overwatch' },
  LunarRift:  { avatar: 'LR', bg: 'linear-gradient(135deg,#f59e0b,#d97706)', status: '⚫ Offline' },
  PhantomMove:{ avatar: 'PM', bg: 'linear-gradient(135deg,#a855f7,#7c3aed)', status: '🟢 Online · Diamond R6' },
};

/* -----------------------------------------------
   CO4: Page Navigation — DOM classList manipulation
   Hides all pages, shows the requested one
----------------------------------------------- */
function showPage(pageId, btn) {
  // CO4: querySelectorAll + forEach to hide all pages
  document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));

  // CO4: getElementById to show target page
  document.getElementById(pageId).classList.add('active');

  // Scroll back to top on page switch
  window.scrollTo(0, 0);
}

/* -----------------------------------------------
   CO3: Login Function
   - Conditional logic (if/else)
   - DOM value reading
   - setTimeout for delayed navigation
----------------------------------------------- */
function doLogin() {
  // CO4: DOM — reading input values
  const email = document.getElementById('login-email').value;
  const pass  = document.getElementById('login-pass').value;

  // CO3: Conditional
  if (!email && !pass) {
    showToast('⚠️ Enter your credentials!', true);
    return;
  }

  showToast('🎮 Logging you in...');

  // CO3: setTimeout — async delay before navigating
  setTimeout(() => showPage('page-home', null), 800);
}

/* -----------------------------------------------
   CO4: Enter key event listeners for login form
   Demonstrates addEventListener usage
----------------------------------------------- */
document.getElementById('login-pass').addEventListener('keydown', function(e) {
  if (e.key === 'Enter') doLogin();
});
document.getElementById('login-email').addEventListener('keydown', function(e) {
  if (e.key === 'Enter') doLogin();
});

/* -----------------------------------------------
   CO4: Game Filter — DOM classList manipulation
   Removes active class from all, adds to clicked one
----------------------------------------------- */
function filterByGame(card, game) {
  // CO4: querySelectorAll + forEach
  document.querySelectorAll('.game-card').forEach(c => c.classList.remove('active-game'));
  card.classList.add('active-game');

  // CO3: Template literal string
  showToast(`Showing players for ${game} 🎮`);
}

/* -----------------------------------------------
   CO4: Match Filter Buttons — DOM toggling
----------------------------------------------- */
function toggleFilter(btn) {
  document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
  btn.classList.add('active');
}

/* -----------------------------------------------
   CO4: Load Chat — DOM content update
   Dynamically changes chat header based on selection
----------------------------------------------- */
function loadChat(name, item) {
  // CO4: Remove active from all chat items
  document.querySelectorAll('.chat-item').forEach(i => i.classList.remove('active-chat'));
  item.classList.add('active-chat');

  // CO3: Object property access
  const data = chatData[name];

  // CO4: DOM manipulation — update multiple elements
  document.getElementById('chat-active-name').textContent     = name;
  document.getElementById('chat-active-avatar').textContent   = data.avatar;
  document.getElementById('chat-active-avatar').style.background = data.bg;
  document.querySelector('.chat-header-status').textContent   = data.status;

  // CO4: Remove unread badge if present
  const badge = item.querySelector('.chat-item-unread');
  if (badge) badge.remove();
}

/* -----------------------------------------------
   CO3 & CO4: Send Message
   - DOM createElement & appendChild
   - Template literals for HTML
   - scrollTop for auto-scroll
   - Array + Math.random() for auto-reply
----------------------------------------------- */

// CO3: Event handler — keydown
function sendMsg(e) {
  if (e.key === 'Enter') sendMsgBtn();
}

function sendMsgBtn() {
  // CO4: Read input value from DOM
  const input = document.getElementById('msg-input');
  const text  = input.value.trim();

  // CO3: Guard clause
  if (!text) return;

  // CO4: Get parent container to append message to
  const msgs = document.getElementById('chat-messages');

  // CO3: Date object + string formatting
  const now  = new Date();
  const hrs  = now.getHours();
  const mins = String(now.getMinutes()).padStart(2, '0');
  const ampm = hrs >= 12 ? 'PM' : 'AM';
  const time = `${hrs}:${mins} ${ampm}`;

  // CO4: createElement — build new message DOM node
  const div       = document.createElement('div');
  div.className   = 'msg sent';

  // CO3: Template literal for dynamic HTML
  div.innerHTML = `
    <div class="msg-avatar" style="background:linear-gradient(135deg,#00f5a0,#00b374)">ZX</div>
    <div>
      <div class="msg-time" style="text-align:right">${time}</div>
      <div class="msg-bubble">${text}</div>
    </div>
  `;

  // CO4: appendChild to add message to DOM
  msgs.appendChild(div);

  // CO4: Auto scroll to bottom
  msgs.scrollTop = msgs.scrollHeight;

  // CO4: Clear input field
  input.value = '';

  // CO3: setTimeout for delayed auto-reply
  setTimeout(() => {
    // CO3: Array of possible replies
    const replies = ['LFG 🔥', 'bet', "let's run it!", 'gg', 'inv me bro', 'W squad 💀', 'on my way 🎮', 'ez clap'];

    // CO3: Math.random() + Math.floor() to pick random reply
    const reply = replies[Math.floor(Math.random() * replies.length)];

    // CO4: Read current chat partner info from DOM
    const activeName   = document.getElementById('chat-active-name').textContent;
    const activeAvatar = document.getElementById('chat-active-avatar').textContent;
    const activeBg     = document.getElementById('chat-active-avatar').style.background;

    // CO4: createElement for auto-reply bubble
    const rDiv     = document.createElement('div');
    rDiv.className = 'msg received';
    rDiv.innerHTML = `
      <div class="msg-avatar" style="background:${activeBg}">${activeAvatar}</div>
      <div>
        <div class="msg-time">${time}</div>
        <div class="msg-bubble">${reply}</div>
      </div>
    `;

    msgs.appendChild(rDiv);
    msgs.scrollTop = msgs.scrollHeight;

  }, 1000 + Math.random() * 1000);  // CO3: Random delay between 1–2s
}

/* -----------------------------------------------
   CO3 & CO4: Toast Notification
   - createElement, appendChild, setTimeout
   - Dynamic styling via JS
----------------------------------------------- */
function showToast(msg, isError = false) {
  // CO4: Remove existing toast if any
  const existing = document.querySelector('.toast');
  if (existing) existing.remove();

  // CO4: createElement — build toast element
  const toast       = document.createElement('div');
  toast.className   = 'toast';
  toast.style.borderColor = isError ? 'var(--accent3)' : 'var(--accent)';
  toast.innerHTML   = msg;

  // CO4: Append to body
  document.body.appendChild(toast);

  // CO3: Auto-remove after 3.1 seconds
  setTimeout(() => toast.remove(), 3100);
}