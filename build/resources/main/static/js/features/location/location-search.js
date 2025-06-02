document.addEventListener("DOMContentLoaded", function () {
    const searchInput = document.getElementById("locationSearch");
    const resultDropdown = document.getElementById("locationResults");
    const hiddenLocationId = document.getElementById("locationId");

    // Function to fetch and render locations based on query
    async function fetchLocations(query = '') {
        try {
            let response = await fetch(`/api/locations?workshopName=${encodeURIComponent(query)}`);
            let locations = await response.json();

            if (locations.length === 0) {
                resultDropdown.innerHTML = `
                    <li class="dropdown-item disabled text-muted text-center">
                        No locations found with that name
                    </li>
                `;
            } else {
                resultDropdown.innerHTML = locations.map(location => `
                    <li>
                        <a class="dropdown-item" href="#" data-uuid="${location.uuid}">${location.workshopName}</a>
                    </li>
                `).join("");

                // Add click event to each dropdown item
                document.querySelectorAll("#locationResults .dropdown-item").forEach(item => {
                    if (!item.classList.contains("disabled")) {
                        item.addEventListener("click", function (e) {
                            e.preventDefault();
                            searchInput.value = this.textContent;
                            hiddenLocationId.value = this.dataset.uuid;
                            resultDropdown.innerHTML = "";
                            resultDropdown.classList.remove("show");
                        });
                    }
                });
            }

            resultDropdown.classList.add("show");
        } catch (error) {
            console.error("Error fetching locations:", error);
        }
    }

    // On input: fetch locations if query length >= 3
    searchInput.addEventListener("input", function () {
        let query = this.value.trim();

        if (query.length < 3) {
            resultDropdown.innerHTML = "";
            resultDropdown.classList.remove("show");
            return;
        }
        fetchLocations(query);
    });

    // On focus: fetch locations regardless of query length
    searchInput.addEventListener("focus", function () {
        fetchLocations(searchInput.value.trim());
    });

    // Close dropdown if clicking outside input and dropdown
    document.addEventListener("click", function (e) {
        if (!searchInput.contains(e.target) && !resultDropdown.contains(e.target)) {
            resultDropdown.classList.remove("show");
        }
    });

    // Support pressing Enter to select the first dropdown item
    searchInput.addEventListener("keydown", function (e) {
        if (e.key === "Enter") {
            e.preventDefault();
            const firstItem = resultDropdown.querySelector(".dropdown-item:not(.disabled)");
            if (firstItem) {
                firstItem.click();
            }
        }
    });
});
