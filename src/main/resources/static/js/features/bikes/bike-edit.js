document.addEventListener("DOMContentLoaded", function () {
    handleBikeFormSubmission();
});

function handleBikeFormSubmission() {
    const form = document.getElementById("bikeForm");
    const bikeId = form.getAttribute("data-bike-id");

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const bikeData = {
            uuid: bikeId,
            brandName: document.getElementById("brandName").value,
            modelName: document.getElementById("modelName").value,
            driveType: document.getElementById("driveType").value,
            motorUuid: document.getElementById("motorModel").value,
            gearSystemUuid: document.getElementById("gearSystem").value,
        };

        console.log("Form submitted with data:", bikeData);

        try {
            const response = await fetch(`/api/bikes/${bikeId}`, {
                method: "PATCH",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify(bikeData)
            });

            if (!response.ok) {
                throw new Error("Failed to update bike.");
            }

            alert("Bike updated successfully!");
            window.location.href = `/technician/bikes/${bikeId}`;
            form.reset();
        } catch (error) {
            console.error("Error:", error);
            alert("Error adding bike.");
        }
    });
}
