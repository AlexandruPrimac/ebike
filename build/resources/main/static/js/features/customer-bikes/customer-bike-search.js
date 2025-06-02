document.addEventListener("DOMContentLoaded", function () {
    const bikeSearch = document.getElementById("bikeSearch");
    const bikeResults = document.getElementById("bikeResults");
    const customerIdField = document.getElementById("customerId");
    const bikeIdField = document.getElementById("bikeId");

    function fetchBikes(query = "") {
        const customerId = customerIdField.value;
        if (!customerId) return;

        fetch(`/api/customers/${customerId}/bikes?q=${encodeURIComponent(query)}`, {
            method: "GET",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + localStorage.getItem("token"),
            },
            credentials: "include",
        })
            .then(response => response.json())
            .then(data => {
                bikeResults.innerHTML = ""; // Clear previous results

                if (data.length === 0) {
                    bikeResults.innerHTML = `<li class="dropdown-item disabled text-muted text-center">No bikes found</li>`;
                } else {
                    data.slice(0, 5).forEach(bike => { // Show only first 5 results
                        const item = document.createElement("li");
                        item.classList.add("dropdown-item");
                        item.textContent = bike.bikeName;
                        item.dataset.bikeId = bike.uuid;
                        item.addEventListener("click", function () {
                            bikeSearch.value = bike.bikeName;
                            bikeIdField.value = bike.uuid;
                            bikeResults.classList.remove("show"); // Hide dropdown
                        });
                        bikeResults.appendChild(item);
                    });
                }

                bikeResults.classList.add("show"); // Show dropdown
            })
            .catch(error => console.error("Error fetching bikes:", error));
    }

    // Show dropdown when input is clicked
    bikeSearch.addEventListener("focus", function () {
        fetchBikes(); // Fetch default list when focused
    });

    // Update dropdown when typing
    bikeSearch.addEventListener("input", function () {
        fetchBikes(this.value);
    });

    // Hide dropdown when clicking outside
    document.addEventListener("click", function (event) {
        if (!bikeSearch.contains(event.target) && !bikeResults.contains(event.target)) {
            bikeResults.classList.remove("show");
        }
    });
});
