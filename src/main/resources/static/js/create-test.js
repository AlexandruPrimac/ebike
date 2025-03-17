document.addEventListener("DOMContentLoaded", function () {
    const customerSelect = document.getElementById("customerId");
    const bikeSelect = document.getElementById("bikeId");
    const createTestButton = document.getElementById("createTestButton");

    // Function to fetch bikes for selected customer
    function fetchBikes(customerId) {
        bikeSelect.innerHTML = '<option value="">-- Select a Bike --</option>'; // Reset dropdown

        if (!customerId) {
            bikeSelect.disabled = true;
            return;
        }

        fetch(`/api/customers/${customerId}/bikes`, {
            method: "GET",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + localStorage.getItem("token"), // Include auth token
            },
            credentials: "include",
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error(`Error ${response.status}: Failed to fetch bikes`);
                }
                return response.json();
            })
            .then(data => {
                if (data.length === 0) {
                    alert("No bikes found for this customer.");
                }
                data.forEach(bike => {
                    const option = document.createElement("option");
                    option.value = bike.uuid;
                    option.textContent = bike.bikeName;
                    bikeSelect.appendChild(option);
                });
                bikeSelect.disabled = false; // Enable dropdown
            })
            .catch(error => {
                console.error("Error fetching bikes:", error);
                alert("Error fetching bikes. Please check console logs.");
            });
    }

    // Event listener for customer selection
    customerSelect.addEventListener("change", function () {
        fetchBikes(this.value);
    });

    // Enable Create Test button when a bike is selected
    bikeSelect.addEventListener("change", function () {
        createTestButton.disabled = !this.value;
    });

    // Handle form submission
    document.getElementById("testForm").addEventListener("submit", function (event) {
        event.preventDefault();

        const formData = new FormData(this);
        const data = {};
        formData.forEach((value, key) => {
            data[key] = value;
        });

        fetch("/api/technicians/tests", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify(data),
            credentials: "include",
        })
            .then(response => {
                if (!response.ok) throw new Error(`Error ${response.status}: Failed to create test`);
                return response.json();
            })
            .then(() => {
                alert("Test created successfully!");
                window.location.href = "/technician/dashboard";
            })
            .catch(error => {
                console.error("Error:", error);
                alert("Error creating test. Check console logs.");
            });
    });
});