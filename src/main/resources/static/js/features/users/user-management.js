document.addEventListener("DOMContentLoaded", function () {
    fetchUsers("users");
});

let allUsers = [];
let selectedRole = "users";

function fetchUsers(role) {
    selectedRole = role;
    let apiUrl = `/api/${role}`;
    fetch(apiUrl)
        .then(response => response.json())
        .then(users => {
            allUsers = users;
            displayUsers(users);
            updateActiveButton(role);
        })
        .catch(error => console.error("Error fetching users:", error));
}

function displayUsers(users) {
    const tableBody = document.querySelector("#userTable tbody");
    tableBody.innerHTML = "";

    users.forEach(user => {
        let row = `<tr>
            <td>${user.username}</td>
            <td>${user.firstName}</td>
            <td>${user.lastName}</td>
            <td>${user.email}</td>
            <td>${user.role}</td>
        </tr>`;
        tableBody.innerHTML += row;
    });
}

function filterTable() {
    const searchQuery = document.getElementById("searchInput").value;

    let apiUrl = `/api/${selectedRole}?email=${searchQuery}`;
    fetch(apiUrl)
        .then(response => response.json())
        .then(users => {
            displayUsers(users);
        })
        .catch(error => console.error("Error fetching search results:", error));
}

function updateActiveButton(role) {
    document.querySelectorAll("#userFilterControls .btn").forEach(btn => {
        btn.classList.remove("btn-primary");
        btn.classList.add("btn-secondary");
    });

    const activeButton = document.querySelector(`[onclick="fetchUsers('${role}')"]`);
    if (activeButton) {
        activeButton.classList.remove("btn-secondary");
        activeButton.classList.add("btn-primary");
    }
}
