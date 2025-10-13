const API_URL =
  window.location.hostname === "localhost"
    ? "http://localhost:8082/bmi"
    : "/bmi";

let deleteTargetName = null;

// Load all persons with optional filter
async function getAll() {
    const searchName = document.getElementById("searchName")?.value || "";
    const filterCategory = document.getElementById("filterCategory")?.value || "";

    let url = API_URL;
    if (searchName) {
        url += `?name=${encodeURIComponent(searchName)}`;
    } else if (filterCategory) {
        url += `?category=${encodeURIComponent(filterCategory)}`;
    }

    const res = await fetch(url);
    const data = await res.json();

    const tbody = document.querySelector("#personsTable tbody");
    if (tbody) {
        tbody.innerHTML = "";
        (Array.isArray(data) ? data : [data]).forEach(p => {
            if (!p.name) return;
            const row = `<tr>
                <td>${p.name}</td>
                <td>${p.age}</td>
                <td>${p.weight}</td>
                <td>${p.height}</td>
                <td>${p.bmi.toFixed(2)}</td>
                <td>${p.category}</td>
                <td>${p.gender}</td>
                <td><button class="btn btn-danger btn-sm" onclick="deletePerson('${p.name}')">Delete</button></td>
            </tr>`;
            tbody.innerHTML += row;
        });
    }
}

// Show delete confirmation modal
function deletePerson(name) {
    deleteTargetName = name;
    document.getElementById("deletePersonName").innerText = name;
    const modal = new bootstrap.Modal(document.getElementById("deleteModal"));
    modal.show();
}

// Confirm delete action
document.getElementById("confirmDeleteBtn")?.addEventListener("click", async () => {
    if (!deleteTargetName) return;

    const res = await fetch(`${API_URL}?name=${encodeURIComponent(deleteTargetName)}`, {
        method: "DELETE"
    });
    const msg = await res.json();

    // Hide delete modal
    const modal = bootstrap.Modal.getInstance(document.getElementById("deleteModal"));
    modal.hide();

    // Show success modal
    showSuccess(msg.message || msg.error);

    getAll();
});

// Show success popup
function showSuccess(message) {
    document.getElementById("successMessage").innerText = message;
    const modal = new bootstrap.Modal(document.getElementById("successModal"));
    modal.show();
}

// Add person (register form)
document.getElementById("addForm")?.addEventListener("submit", async (e) => {
    e.preventDefault();

    const data = new URLSearchParams();
    data.append("name", document.getElementById("name").value);
    data.append("age", document.getElementById("age").value);
    data.append("weight", document.getElementById("weight").value);
    data.append("height", document.getElementById("height").value);
    data.append("gender", document.getElementById("gender").value);

    const res = await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: data
    });

    const msg = await res.json();

    // Show success modal
    document.getElementById("successMessage").innerText = msg.message || msg.error;
    const modal = new bootstrap.Modal(document.getElementById("successModal"));
    modal.show();

    // After clicking OK → go back to index.html
    document.getElementById("successModal").addEventListener("hidden.bs.modal", () => {
        window.location = "index.html";
    }, { once: true });
});

// Auto-load list if on index page
if (document.getElementById("personsTable")) {
    getAll();
}
