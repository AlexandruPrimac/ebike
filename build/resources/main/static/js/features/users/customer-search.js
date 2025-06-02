document.addEventListener("DOMContentLoaded", function () {
    const searchInput = document.getElementById("customerSearch");
    const resultDropdown = document.getElementById("customerResults");
    const hiddenCustomerId = document.getElementById("customerId");

    searchInput.addEventListener("input", async function () {
        let query = this.value.trim();

        if (query.length < 3) {
            resultDropdown.innerHTML = "";
            resultDropdown.classList.remove("show");
            return;
        }

        try {
            let response = await fetch(`/api/customers?email=${encodeURIComponent(query)}`);
            let customers = await response.json();

            if (customers.length === 0) {
                resultDropdown.innerHTML = `
                    <li class="dropdown-item disabled text-muted text-center">
                        No customers found with that email or name
                    </li>
                `;
            } else {
                resultDropdown.innerHTML = customers.map(customer => `
                    <li class="dropdown-item" href="#" data-uuid="${customer.uuid}">
                          ${customer.firstName} ${customer.lastName} (${customer.email})
                    </li>
                `).join("");

                document.querySelectorAll("#customerResults .dropdown-item").forEach(item => {
                    if (!item.classList.contains("disabled")) {
                        item.addEventListener("click", function (e) {
                            e.preventDefault();
                            searchInput.value = this.textContent;
                            hiddenCustomerId.value = this.dataset.uuid;
                            resultDropdown.innerHTML = "";
                            resultDropdown.classList.remove("show");
                        });
                    }
                });
            }

            resultDropdown.classList.add("show");

        } catch (error) {
            console.error("Error fetching customers:", error);
        }
    });

    document.addEventListener("click", function (e) {
        if (!searchInput.contains(e.target)) {
            resultDropdown.classList.remove("show");
        }
    });
});
