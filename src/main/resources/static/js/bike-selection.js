import { handleBikeFormSubmission } from "./customer-add-bike.js";  // Corrected import path

document.addEventListener("DOMContentLoaded", function() {
    fetch('/api/bikes')
        .then(response => response.json())
        .then(data => {
            const bikeModelSelect = document.getElementById("bikeModel");

            // Populate the select dropdown with options
            data.forEach(bike => {
                const option = document.createElement("option");
                option.value = bike.uuid;
                option.textContent = `${bike.brandName} - ${bike.modelName} (${bike.driveType})`;
                bikeModelSelect.appendChild(option);
            });
        })
        .catch(error => {
            console.error("Error fetching bike models:", error);
            alert("Failed to load bike models.");
        });

    handleBikeFormSubmission();
});
