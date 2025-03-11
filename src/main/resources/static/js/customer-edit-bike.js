export function handleBikeEditFormSubmission() {
    const form = document.getElementById("bikeFormEdit");
    const customerId = document.body.getAttribute("data-customer-id");
    const bikeId = form.getAttribute("data-bike-id");

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const bikeData = {
            bikeName: document.getElementById("bikeName").value,
            frameNumber: document.getElementById("frameNumber").value,
            bikeSize: document.getElementById("bikeSize").value,
        };

        try {
            const response = await fetch(`/api/customers/${customerId}/bikes/${bikeId}`, {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify(bikeData),
            });

            if (!response.ok) {
                throw new Error("Failed to update bike.");
            }

            alert("Bike updated successfully!");
            // Optional: Redirect or refresh
            window.location.href = `/customer-bikes/${bikeId}`;
        } catch (error) {
            console.error("Error:", error);
            alert("Error updating bike.");
        }
    });
}

document.addEventListener("DOMContentLoaded", function () {
    handleBikeEditFormSubmission();
});
