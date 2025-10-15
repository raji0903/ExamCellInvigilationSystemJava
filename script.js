/* ====== LOCAL STORAGE DATA ====== */
let duties = JSON.parse(localStorage.getItem("duties")) || [];
let rooms = JSON.parse(localStorage.getItem("rooms")) || [
  { room: "A101", capacity: 30, available: true },
  { room: "A102", capacity: 25, available: true },
  { room: "B201", capacity: 40, available: true }
];

/* ====== RENDER ROOMS ====== */
function renderRooms() {
  const container = document.getElementById("roomList");
  container.innerHTML = "";

  if (rooms.length === 0) {
    container.innerHTML = "<p>No rooms available yet.</p>";
    return;
  }

  rooms.forEach((r, i) => {
    const div = document.createElement("div");
    div.classList.add("card");
    div.innerHTML = `
      <h3>${r.room}</h3>
      <p>Capacity: ${r.capacity}</p>
      <p>Status: <strong style="color:${r.available ? 'green' : 'red'}">${r.available ? 'Free' : 'Occupied'}</strong></p>
      <button onclick="deleteRoom(${i})" class="delete-btn">Delete</button>
    `;
    container.appendChild(div);
  });
}

document.getElementById("roomForm").addEventListener("submit", (e) => {
  e.preventDefault();
  const room = document.getElementById("roomName").value.trim();
  const capacity = parseInt(document.getElementById("capacity").value);

  if (!room || !capacity) {
    alert("Please fill all room details!");
    return;
  }

  rooms.push({ room, capacity, available: true });
  localStorage.setItem("rooms", JSON.stringify(rooms));
  renderRooms();
  document.getElementById("roomForm").reset();
});

function deleteRoom(index) {
  rooms.splice(index, 1);
  localStorage.setItem("rooms", JSON.stringify(rooms));
  renderRooms();
}

/* ====== RENDER DUTIES ====== */
function renderDuties() {
  const container = document.getElementById("dutyList");
  container.innerHTML = "";

  if (duties.length === 0) {
    container.innerHTML = "<p>No invigilation duties assigned yet.</p>";
    return;
  }

  duties.forEach((duty, index) => {
    const div = document.createElement("div");
    div.classList.add("card");
    div.innerHTML = `
      <h3>${duty.name}</h3>
      <p><strong>Date:</strong> ${duty.date}</p>
      <p><strong>Room:</strong> ${duty.room}</p>
      <p><strong>Session:</strong> ${duty.session}</p>
      <button onclick="deleteDuty(${index})" class="delete-btn">Delete</button>
    `;
    container.appendChild(div);
  });
}

/* ====== ADD NEW DUTY ====== */
document.getElementById("dutyForm").addEventListener("submit", (e) => {
  e.preventDefault();

  const name = document.getElementById("name").value.trim();
  const date = document.getElementById("date").value;
  const session = document.getElementById("session").value;

  if (!name || !date || !session) {
    alert("⚠ Please fill out all fields!");
    return;
  }

  const freeRoom = rooms.find(r => r.available);
  if (!freeRoom) {
    alert("❌ No free rooms available!");
    return;
  }

  freeRoom.available = false;

  const newDuty = { name, date, room: freeRoom.room, session };
  duties.push(newDuty);

  localStorage.setItem("duties", JSON.stringify(duties));
  localStorage.setItem("rooms", JSON.stringify(rooms));

  document.getElementById("dutyForm").reset();
  renderDuties();
  renderRooms();

  alert(`✅ Duty assigned to ${name} in Room ${freeRoom.room}`);
});

/* ====== DELETE DUTY ====== */
function deleteDuty(index) {
  if (confirm("Are you sure you want to delete this duty?")) {
    const roomToFree = duties[index].room;
    const room = rooms.find(r => r.room === roomToFree);
    if (room) room.available = true;

    duties.splice(index, 1);
    localStorage.setItem("duties", JSON.stringify(duties));
    localStorage.setItem("rooms", JSON.stringify(rooms));

    renderDuties();
    renderRooms();
  }
}

/* ====== THEME TOGGLE ====== */
function toggleTheme() {
  document.body.classList.toggle("dark-mode");
  const theme = document.body.classList.contains("dark-mode") ? "dark" : "light";
  localStorage.setItem("theme", theme);
}

function loadTheme() {
  const theme = localStorage.getItem("theme");
  if (theme === "dark") document.body.classList.add("dark-mode");
}

/* ====== INITIAL RENDER ====== */
loadTheme();
renderRooms();
renderDuties();
