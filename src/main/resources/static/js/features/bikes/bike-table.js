document.addEventListener("DOMContentLoaded", function () {
    const bikeTableBody = document.querySelector("#bikeTable tbody");

    // Get base URL from HTML element
    const baseUrlElement = document.getElementById("bikeBaseUrl");
    const baseUrl = baseUrlElement ? baseUrlElement.dataset.url : '/technician/bikes'; // Default fallback

    fetch('/api/bikes')
        .then(response => response.json())
        .then(data => {
            bikeTableBody.innerHTML = ''; // Clear existing rows

            data.forEach(bike => {
                const row = document.createElement("tr");

                row.innerHTML = `
                    <td>${bike.brandName || '-'}</td>
                    <td>${bike.modelName || '-'}</td>
                    <td>${bike.driveType.toLowerCase()|| '-'}</td>
                    <td>
                        <a href="${baseUrl}/${bike.uuid}" class="btn btn-warning">View</a>
                    </td>
                `;

                bikeTableBody.appendChild(row);
            });
        })
        .catch(error => {
            console.error("Error fetching bike models:", error);
            bikeTableBody.innerHTML = `
                <tr>
                    <td colspan="4" class="text-center text-danger">
                        Failed to load bike models. Please try again later.
                    </td>
                </tr>
            `;
        });
});

document.addEventListener('DOMContentLoaded', function () {
    const brandFilter = document.getElementById('brandFilter');
    const modelFilter = document.getElementById('modelFilter');
    const driveFilter = document.getElementById('driveFilter');

    // Apply filter when any filter is changed
    brandFilter.addEventListener('change', filterTable);
    modelFilter.addEventListener('change', filterTable);
    driveFilter.addEventListener('change', filterTable);

    function filterTable() {
        const brand = brandFilter.value.toLowerCase();
        const model = modelFilter.value.toLowerCase();
        const drive = driveFilter.value.toLowerCase();

        const rows = document.querySelectorAll('#bikeTable tbody tr');
        let anyVisible = false;

        rows.forEach(row => {
            const rowBrand = row.cells[0].innerText.toLowerCase();
            const rowModel = row.cells[1].innerText.toLowerCase();
            const rowDrive = row.cells[2].innerText.toLowerCase();

            // Apply filter checks for each row
            const matchesBrand = !brand || rowBrand.includes(brand);
            const matchesModel = !model || rowModel.includes(model);
            const matchesDrive = !drive || rowDrive.includes(drive);

            if (matchesBrand && matchesModel && matchesDrive) {
                row.style.display = '';
                anyVisible = true;
            } else {
                row.style.display = 'none';
            }
        });

        // Show "No results found" message if no rows match
        const noResultsMessage = document.getElementById('noResultsMessage');
        if (anyVisible) {
            noResultsMessage.style.display = 'none';
        } else {
            noResultsMessage.style.display = 'block';
        }
    }
});