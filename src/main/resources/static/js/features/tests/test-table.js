document.addEventListener("DOMContentLoaded", function () {
    // DOM elements
    const bikeTableBody = document.querySelector("#bikeTable tbody");
    const statusFilter = document.getElementById('statusFilter');
    const technicianFilter = document.getElementById('technicianFilter');
    const locationFilter = document.getElementById('locationFilter');
    const noTestsMessage = document.getElementById('noTestsMessage');

    // Safely get the base URL for the View button
    const baseUrlElement = document.querySelector("#testBaseUrl");
    if (!baseUrlElement) {
        console.error("Error: testBaseUrl element not found.");
        return;
    }
    const baseUrl = baseUrlElement.dataset.url;

    // Fetch and populate test data
    function loadTests() {
        fetch('/api/tests')
            .then(response => {
                if (!response.ok) {
                    throw new Error('Network response was not ok');
                }
                return response.json();
            })
            .then(data => {
                // Clear existing rows
                bikeTableBody.innerHTML = '';

                if (data.length === 0) {
                    noTestsMessage.style.display = 'block';
                    return;
                }

                // Populate table with new data
                data.forEach(test => {
                    const row = document.createElement("tr");

                    row.innerHTML = `
                        <td>${test.uuid}</td>
                        <td>${test.testStatus}</td>
                        <td>${new Date(test.createdAt).toLocaleString()}</td>
                        <td>${test.technicianId || '-'}</td>
                        <td>${test.locationId || '-'}</td>
                        <td>
                            <a href="${baseUrl}/${test.uuid}" class="btn btn-warning">View</a>
                        </td>
                    `;

                    bikeTableBody.appendChild(row);
                });

                // Apply any existing filters
                filterTable();
            })
            .catch(error => {
                console.error("Error fetching tests:", error);
                noTestsMessage.style.display = 'block';
                alert("Failed to load tests. Please try again later.");
            });
    }

    // Filter table based on selected filters
    function filterTable() {
        const status = statusFilter.value.toLowerCase();
        const technician = technicianFilter.value.toLowerCase();
        const location = locationFilter.value.toLowerCase();

        const rows = bikeTableBody.querySelectorAll('tr');
        let anyVisible = false;

        rows.forEach(row => {
            const rowStatus = row.cells[1].textContent.toLowerCase();
            const rowTechnician = row.cells[3].textContent.toLowerCase();
            const rowLocation = row.cells[4].textContent.toLowerCase();

            const matchesStatus = !status || rowStatus.includes(status);
            const matchesTechnician = !technician || rowTechnician.includes(technician);
            const matchesLocation = !location || rowLocation.includes(location);

            if (matchesStatus && matchesTechnician && matchesLocation) {
                row.style.display = '';
                anyVisible = true;
            } else {
                row.style.display = 'none';
            }
        });

        // Show/hide no tests message
        noTestsMessage.style.display = anyVisible || rows.length === 0 ? 'none' : 'block';
    }

    // Event listeners for filter changes
    statusFilter.addEventListener('change', filterTable);
    technicianFilter.addEventListener('change', filterTable);
    locationFilter.addEventListener('change', filterTable);

    // Initial load
    loadTests();
});