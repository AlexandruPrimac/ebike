document.addEventListener("DOMContentLoaded", function () {
    const searchInput = document.getElementById("locationSearch");
    const resultDropdown = document.getElementById("locationResults");
    const hiddenLocationId = document.getElementById("locationId");

    searchInput.addEventListener("input", async function () {
        let query = this.value.trim();

        if (query.length < 3) {
            resultDropdown.innerHTML = "";
            resultDropdown.classList.remove("show");
            return;
        }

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
    });

    document.addEventListener("click", function (e) {
        if (!searchInput.contains(e.target)) {
            resultDropdown.classList.remove("show");
        }
    });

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
