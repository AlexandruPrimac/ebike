document.addEventListener("DOMContentLoaded", function () {
    const bikeTableBody = document.querySelector("#bikeTable tbody");

    fetch('/api/bikes')
        .then(response => response.json())
        .then(data => {
            data.forEach(bike => {
                const row = document.createElement("tr");

                row.innerHTML = `
                    <td>${bike.brandName}</td>
                    <td>${bike.modelName}</td>
                    <td>${bike.driveType}</td>
                    <td>
                        <a href="/technician/bikes/${bike.uuid}" class="btn btn-warning">View</a>
                    </td>
                `;

                bikeTableBody.appendChild(row);
            });
        })
        .catch(error => {
            console.error("Error fetching bike models:", error);
            alert("Failed to load bike models.");
        });
});
