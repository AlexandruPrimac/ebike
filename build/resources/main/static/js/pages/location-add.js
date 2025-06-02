document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("locationForm");

    form.addEventListener("submit", async (e) => {
        e.preventDefault();

        const locationData = {
            workshopName: document.getElementById("workshopName").value.trim(),
            address: document.getElementById("address").value.trim(),
            city: document.getElementById("city").value.trim(),
            Country: document.getElementById("country").value.trim(),
            postalCode: document.getElementById("postalCode").value.trim()
        };

        try {
            const response = await fetch("/api/locations/{id}/create-location", {
                method: "POST",
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(locationData)
            });

            if (response.status === 201) {
                alert("Location created successfully!");
                window.location.href = "/location-all";
            } else if (response.status === 403) {
                alert("You do not have permission to create locations.");
            } else {
                alert("Failed to create location.");
            }
        } catch (err) {
            console.error("Error creating location:", err);
            alert("An error occurred while creating the location.");
        }
    });
});