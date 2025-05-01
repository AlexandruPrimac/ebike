document.addEventListener("DOMContentLoaded", function () {
    const bikeTableBody = document.querySelector("#bikeTable tbody");

    // Safely get the base URL for the View button
    const baseUrlElement = document.querySelector("#testBaseUrl");
    if (!baseUrlElement) {
        console.error("Error: testBaseUrl element not found.");
        return;
    }
    const baseUrl = baseUrlElement.dataset.url;

    fetch('/api/tests')
        .then(response => response.json())
        .then(data => {
            data.forEach(test => {
                const row = document.createElement("tr");

                row.innerHTML = `
                    <td>${test.uuid}</td>
                    <td>${test.testStatus}</td>
                    <td>${test.createdAt}</td>
                    <td>${test.technicianId || '-'}</td>
                    <td>${test.locationId || '-'}</td>
                    <td>
                        <a href="${baseUrl}/${test.uuid}" class="btn btn-warning">View</a>
                    </td>
                `;

                bikeTableBody.appendChild(row);
            });
        })
        .catch(error => {
            console.error("Error fetching tests:", error);
            alert("Failed to load tests.");
        });
});
