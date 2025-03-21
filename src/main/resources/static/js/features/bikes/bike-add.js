document.addEventListener("DOMContentLoaded", function () {
    handleBikeFormSubmission();
});

function handleBikeFormSubmission() {
    const form = document.getElementById("bikeForm");

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const bikeData = {
            brandName: document.getElementById("brandName").value,
            modelName: document.getElementById("modelName").value,
            driveType: document.getElementById("driveType").value,
            motorUuid: document.getElementById("motorModel").value,
            gearSystemUuid: document.getElementById("gearSystem").value,
        };

        console.log("Form submitted with data:", bikeData);

        try {
            const response = await fetch("/api/bikes", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                },
                body: JSON.stringify(bikeData)
            });

            if (!response.ok) {
                throw new Error("Failed to add bike.");
            }

            alert("Bike added successfully!");
            form.reset();
        } catch (error) {
            console.error("Error:", error);
            alert("Error adding bike.");
        }
    });
}
