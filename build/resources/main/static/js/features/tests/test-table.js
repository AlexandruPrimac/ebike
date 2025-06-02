document.addEventListener("DOMContentLoaded", function () {
    // DOM elements
    const bikeTableBody = document.querySelector("#bikeTable tbody");
    const statusFilter = document.getElementById('statusFilter');
    const technicianFilter = document.getElementById('technicianFilter');
    const locationFilter = document.getElementById('locationFilter');
    const noTestsMessage = document.getElementById('noTestsMessage');

    // Fetch and populate test data
    function loadTests() {
        fetch('/api/tests')
            .then(response => {
                if (!response.ok) throw new Error('Network response was not ok');
                return response.json();
            })
            .then(data => {
                bikeTableBody.innerHTML = '';
                if (data.length === 0) {
                    noTestsMessage.style.display = 'block';
                    return;
                }
                noTestsMessage.style.display = 'none';

                data.forEach(test => {
                    const isArchived = test.testStatus === "ARCHIVED";

                    const row = document.createElement("tr");
                    if (isArchived) {
                        row.style.backgroundColor = "#d3d3d3"; // light gray
                    }

                    row.innerHTML = `
                        <td>${test.uuid}</td>
                        <td>${test.testStatus}</td>
                        <td>${new Date(test.createdAt).toLocaleString()}</td>
                        <td>${test.technicianId || '-'}</td>
                        <td>${test.locationId || '-'}</td>
                        <td>
                            <a href="tests/${test.uuid}" class="btn btn-warning view-btn" ${isArchived ? 'tabindex="-1" aria-disabled="true" style="pointer-events:none;opacity:0.5;"' : ''}>View</a>
                        </td>
                        ${window.hasArchivePermission ? `
                        <td>
                            <button class="btn btn-sm ${isArchived ? 'btn-success' : 'btn-primary'} archive-btn" data-test-id="${test.uuid}">
                                ${isArchived ? 'Unarchive' : 'Archive'}
                            </button>
                        </td>` : '<td></td>'}
                    `;

                    bikeTableBody.appendChild(row);

                    // Only attach listener if user has permission and button exists
                    const archiveButton = row.querySelector('.archive-btn');
                    if (archiveButton) {
                        archiveButton.addEventListener('click', () => {
                            const testId = archiveButton.getAttribute('data-test-id');
                            if (isArchived) {
                                // Unarchive
                                fetch(`api/tests/unarchive/${testId}`, {
                                    method: 'POST',
                                    headers: { 'Content-Type': 'application/json' }
                                })
                                    .then(response => {
                                        if (!response.ok) throw new Error("Failed to unarchive");
                                        alert("Test unarchived successfully.");
                                        loadTests();
                                    })
                                    .catch(error => {
                                        console.error("Unarchive error:", error);
                                        alert("Could not unarchive the test.");
                                    });
                            } else {
                                // Archive
                                if (confirm("Are you sure you want to archive this test?")) {
                                    fetch(`api/tests/archive/${testId}`, {
                                        method: 'POST',
                                        headers: { 'Content-Type': 'application/json' }
                                    })
                                        .then(response => {
                                            if (!response.ok) throw new Error("Failed to archive");
                                            alert("Test archived successfully.");
                                            loadTests();
                                        })
                                        .catch(error => {
                                            console.error("Archive error:", error);
                                            alert("Could not archive the test.");
                                        });
                                }
                            }
                        });
                    }
                });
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

    // Event listeners for filters
    statusFilter.addEventListener('change', filterTable);
    technicianFilter.addEventListener('change', filterTable);
    locationFilter.addEventListener('change', filterTable);

    // Initial load
    loadTests();
});
