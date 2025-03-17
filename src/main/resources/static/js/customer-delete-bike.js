export function handleBikeDeleteFormSubmission() {
    const form = document.getElementById("bikeFormDelete");
    const customerId = document.body.getAttribute("data-customer-id");
    const bikeId = document.body.getAttribute("data-bike-id");

    form.addEventListener("submit", async function (event) {
        event.preventDefault();

        const confirmation = confirm("Are you sure you want to delete this bike?");
        if (!confirmation) {
            return;
        }

        try {
            const response = await fetch(`/api/customers/${customerId}/bikes/${bikeId}`, {
                method: "DELETE",
                headers: {
                    "Content-Type": "application/json",
                },
            });

            if (!response.ok) {
                throw new Error("Failed to delete bike.");
            }

            alert("Bike deleted successfully!");
            window.location.href = "/customer/dashboard";
        } catch (error) {
            console.error("Error:", error);
            alert("Error deleting bike.");
        }
    });
}

document.addEventListener("DOMContentLoaded", function () {
    handleBikeDeleteFormSubmission();
});
