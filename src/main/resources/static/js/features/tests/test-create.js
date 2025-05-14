document.addEventListener("DOMContentLoaded", function () {
    // Function to get form data
    function getFormData() {
        const customerId = document.getElementById("customerId").value;
        const bikeId = document.getElementById("bikeId").value;
        const plannedTestIds = Array.from(document.querySelectorAll('input[name="plannedTests"]:checked'))
            .map(checkbox => checkbox.value);
        const locationId = document.getElementById("locationId").value;

        console.log("Customer ID:", customerId);
        console.log("Bike ID:", bikeId);
        console.log("Planned Test IDs:", plannedTestIds);
        console.log("Location Selected: ", locationId)

        return {
            customerId,
            bikeId,
            plannedTestIds,
            locationId,
        };
    }

    // Handle form submission
    document.getElementById("testForm").addEventListener("submit", function (event) {
        event.preventDefault();

        const formData = getFormData();

        // Check if required values are selected
        if (!formData.customerId || !formData.bikeId || formData.plannedTestIds.length === 0 || !formData.locationId) {
            console.log("Please select all required fields.");
            alert("Please fill in all required fields.");
            return;
        }

        // Prepare the data to be sent in the POST request
        const data = {
            customerId: formData.customerId,
            bikeId: formData.bikeId,
            plannedTestIds: formData.plannedTestIds,
            locationId: formData.locationId,
        };

        // Send the POST request
        fetch("/api/tests", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + localStorage.getItem("token"),
            },
            body: JSON.stringify(data),
            credentials: "include",
        })
            .then(response => {
                if (!response.ok) throw new Error(`Error ${response.status}: Failed to create test`);
                return response.json();
            })
            .then(responseData => {
                const testId = responseData.uuid;
                if (testId) {
                    alert("Test created successfully!");
                    window.location.href = `/tests/${testId}`;
                } else {
                    throw new Error("Test ID not found in the response.");
                }
            })
            .catch(error => {
                console.error("Error:", error);
                alert("Error creating test. Check console logs.");
            });
    });
});
