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
                    <td>${bike.driveType || '-'}</td>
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