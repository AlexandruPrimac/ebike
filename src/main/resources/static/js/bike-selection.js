document.addEventListener("DOMContentLoaded", function () {
    const bikeModelSelect = document.getElementById("bikeModel");
    const selectedBikeUuid = bikeModelSelect.getAttribute("data-selected-bike");

    fetch('/api/bikes')
        .then(response => response.json())
        .then(data => {
            data.forEach(bike => {
                const option = document.createElement("option");
                option.value = bike.uuid;
                option.textContent = `${bike.brandName} - ${bike.modelName} (${bike.driveType})`;

                if (bike.uuid === selectedBikeUuid) {
                    option.selected = true;
                }

                bikeModelSelect.appendChild(option);
            });
        })
        .catch(error => {
            console.error("Error fetching bike models:", error);
            alert("Failed to load bike models.");
        });
});
