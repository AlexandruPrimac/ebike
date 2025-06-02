document.addEventListener("DOMContentLoaded", function () {
    const searchInput = document.getElementById("uuidSearch");
    const tableRows = document.querySelectorAll("table tbody tr");

    searchInput.addEventListener("input", function () {
        const query = searchInput.value.trim().toLowerCase();

        tableRows.forEach(row => {
            const uuidCell = row.querySelector("td:first-child");
            const uuidText = uuidCell.textContent.toLowerCase();
            row.style.display = uuidText.includes(query) ? "" : "none";
        });
    });
});