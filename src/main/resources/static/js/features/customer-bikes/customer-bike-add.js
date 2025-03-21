export function handleBikeFormSubmission() {
    const form = document.getElementById("bikeForm");
    const customerId = document.body.getAttribute("data-customer-id");

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const bikeData = {
            bikeId: document.getElementById("bikeModel").value,
            bikeName: document.getElementById("bikeName").value,
            frameNumber: document.getElementById("frameNumber").value,
            bikeSize: document.getElementById("bikeSize").value,
        };

        console.log("Form submitted with data:", bikeData);

        try {
            const response = await fetch("/api/customers/" + customerId + "/bikes", {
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
            // Redirect to the customer dashboard
            window.location.href = "/customer/dashboard";
        } catch (error) {
            console.error("Error:", error);
            alert("Error adding bike.");
        }
    });
}

document.addEventListener("DOMContentLoaded", function () {
    handleBikeFormSubmission();
});
