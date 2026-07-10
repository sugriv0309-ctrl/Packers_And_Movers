// ---- Simple auth helpers ----
function getToken() { return localStorage.getItem("admin_token"); }
function setToken(t) { localStorage.setItem("admin_token", t); }
function clearToken() { localStorage.removeItem("admin_token"); }

async function api(path, options = {}) {
  const res = await fetch(`${API_BASE_URL}${path}`, {
    ...options,
    headers: {
      "Content-Type": "application/json",
      ...(getToken() ? { Authorization: `Bearer ${getToken()}` } : {}),
      ...(options.headers || {}),
    },
  });
  const data = await res.json().catch(() => ({}));
  if (!res.ok) throw new Error(data.message || `Request failed (${res.status})`);
  return data;
}

// ---- Login ----
const loginView = document.getElementById("login-view");
const appView = document.getElementById("app-view");

document.getElementById("login-btn").addEventListener("click", async () => {
  const email = document.getElementById("login-email").value.trim();
  const password = document.getElementById("login-password").value;
  const errorEl = document.getElementById("login-error");
  errorEl.textContent = "";
  try {
    const res = await api("/api/auth/login", { method: "POST", body: JSON.stringify({ email, password }) });
    if (res.data.role !== "admin") {
      errorEl.textContent = "This account is not an admin.";
      return;
    }
    setToken(res.data.token);
    showApp();
  } catch (e) {
    errorEl.textContent = e.message;
  }
});

document.getElementById("logout-btn").addEventListener("click", () => {
  clearToken();
  loginView.classList.remove("hidden");
  appView.classList.add("hidden");
});

function showApp() {
  loginView.classList.add("hidden");
  appView.classList.remove("hidden");
  loadDashboard();
}

if (getToken()) showApp();

// ---- Sidebar nav ----
document.querySelectorAll(".nav-item").forEach((btn) => {
  btn.addEventListener("click", () => {
    document.querySelectorAll(".nav-item").forEach((b) => b.classList.remove("active"));
    btn.classList.add("active");
    document.querySelectorAll(".view").forEach((v) => v.classList.add("hidden"));
    const view = btn.dataset.view;
    document.getElementById(`view-${view}`).classList.remove("hidden");
    if (view === "dashboard") loadDashboard();
    if (view === "movers") loadPendingMovers();
    if (view === "users") loadUsers();
    if (view === "bookings") loadBookings();
  });
});

// ---- Dashboard ----
async function loadDashboard() {
  const grid = document.getElementById("stat-grid");
  grid.innerHTML = `<div class="empty-msg">Loading…</div>`;
  try {
    const res = await api("/api/admin/analytics");
    const d = res.data;
    grid.innerHTML = `
      ${statCard(d.totalCustomers, "Customers")}
      ${statCard(d.totalMovers, "Movers")}
      ${statCard(d.verifiedMovers, "Verified movers")}
      ${statCard(d.totalBookings, "Total bookings")}
      ${statCard(d.completedBookings, "Completed moves")}
      ${statCard("₹" + Math.round(d.totalRevenue).toLocaleString(), "Total revenue")}
      ${statCard("₹" + Math.round(d.totalCommissionEarned).toLocaleString(), "Commission earned")}
    `;
  } catch (e) {
    grid.innerHTML = `<div class="empty-msg">${e.message}</div>`;
  }
}
function statCard(value, label) {
  return `<div class="stat-card"><div class="value">${value}</div><div class="label">${label}</div></div>`;
}

// ---- Mover verification ----
async function loadPendingMovers() {
  const list = document.getElementById("movers-list");
  list.innerHTML = `<div class="empty-msg">Loading…</div>`;
  try {
    const res = await api("/api/admin/movers/pending");
    if (res.data.length === 0) {
      list.innerHTML = `<div class="empty-msg">No movers awaiting verification 🎉</div>`;
      return;
    }
    list.innerHTML = res.data
      .map(
        (m) => `
      <div class="card-row" id="mover-${m._id}">
        <div>
          <strong>${m.user?.name || "Unknown"}</strong> — ${m.companyName || "No company name"}
          <div class="meta">${m.user?.email || ""} · ${m.user?.phone || ""} · GST: ${m.gstNumber || "—"}</div>
        </div>
        <div>
          <button class="btn-sm btn-approve" onclick="verifyMover('${m._id}', 'verified')">Approve</button>
          <button class="btn-sm btn-reject" onclick="verifyMover('${m._id}', 'rejected')">Reject</button>
        </div>
      </div>`
      )
      .join("");
  } catch (e) {
    list.innerHTML = `<div class="empty-msg">${e.message}</div>`;
  }
}

async function verifyMover(id, status) {
  try {
    await api(`/api/admin/movers/${id}/verify`, { method: "PUT", body: JSON.stringify({ status }) });
    document.getElementById(`mover-${id}`).remove();
  } catch (e) {
    alert(e.message);
  }
}

// ---- Users ----
document.getElementById("user-role-filter").addEventListener("change", loadUsers);

async function loadUsers() {
  const tbody = document.querySelector("#users-table tbody");
  const role = document.getElementById("user-role-filter").value;
  tbody.innerHTML = `<tr><td colspan="6" class="empty-msg">Loading…</td></tr>`;
  try {
    const res = await api(`/api/admin/users${role ? `?role=${role}` : ""}`);
    if (res.data.length === 0) {
      tbody.innerHTML = `<tr><td colspan="6" class="empty-msg">No users found</td></tr>`;
      return;
    }
    tbody.innerHTML = res.data
      .map(
        (u) => `
      <tr id="user-${u._id}">
        <td>${u.name}</td>
        <td>${u.email}</td>
        <td>${u.phone}</td>
        <td>${u.role}</td>
        <td><span class="status-pill status-${u.isActive ? "active" : "inactive"}">${u.isActive ? "Active" : "Inactive"}</span></td>
        <td><button class="btn-sm btn-toggle" onclick="toggleUser('${u._id}', ${!u.isActive})">${u.isActive ? "Deactivate" : "Activate"}</button></td>
      </tr>`
      )
      .join("");
  } catch (e) {
    tbody.innerHTML = `<tr><td colspan="6" class="empty-msg">${e.message}</td></tr>`;
  }
}

async function toggleUser(id, newStatus) {
  try {
    await api(`/api/admin/users/${id}/status`, { method: "PUT", body: JSON.stringify({ isActive: newStatus }) });
    loadUsers();
  } catch (e) {
    alert(e.message);
  }
}

// ---- Bookings ----
document.getElementById("booking-status-filter").addEventListener("change", loadBookings);

async function loadBookings() {
  const tbody = document.querySelector("#bookings-table tbody");
  const status = document.getElementById("booking-status-filter").value;
  tbody.innerHTML = `<tr><td colspan="7" class="empty-msg">Loading…</td></tr>`;
  try {
    const res = await api(`/api/admin/bookings${status ? `?status=${status}` : ""}`);
    if (res.data.length === 0) {
      tbody.innerHTML = `<tr><td colspan="7" class="empty-msg">No bookings found</td></tr>`;
      return;
    }
    tbody.innerHTML = res.data
      .map(
        (b) => `
      <tr>
        <td>${b.pickupAddress.city} → ${b.dropAddress.city}</td>
        <td>${b.customer?.name || "—"}</td>
        <td>${b.assignedMover?.name || "—"}</td>
        <td>${(b.moveDate || "").slice(0, 10)}</td>
        <td>₹${Math.round(b.finalPrice || b.estimatedPrice || 0)}</td>
        <td><span class="status-pill status-${b.status}">${b.status.replace("_", " ")}</span></td>
        <td>${documentLinks(b._id)}</td>
      </tr>`
      )
      .join("");
  } catch (e) {
    tbody.innerHTML = `<tr><td colspan="7" class="empty-msg">${e.message}</td></tr>`;
  }
}

function documentLinks(bookingId) {
  const docs = [
    ["receipt", "Receipt"],
    ["quotation", "Quote"],
    ["consignment-note", "CN"],
    ["packing-list", "Packing"],
    ["invoice", "Invoice"],
    ["money-receipt", "Payment"],
  ];
  return docs
    .map(
      ([path, label]) =>
        `<a class="doc-link" href="${API_BASE_URL}/api/documents/booking/${bookingId}/${path}?token=${encodeURIComponent(getToken())}" target="_blank" rel="noopener">${label}</a>`
    )
    .join(" · ");
}
