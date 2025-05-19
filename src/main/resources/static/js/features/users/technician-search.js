function filterTable() {
    const searchQuery = document.getElementById("searchInput").value.toLowerCase();
    const table = document.querySelector("table tbody");
    const rows = table.querySelectorAll("tr");

    rows.forEach(row => {
        const emailCell = row.querySelector("td:nth-child(2)"); // assuming 2nd column is email
        const email = emailCell.textContent.toLowerCase();

        if (email.includes(searchQuery)) {
            row.style.display = "";
        } else {
            row.style.display = "none";
        }
    });
}
