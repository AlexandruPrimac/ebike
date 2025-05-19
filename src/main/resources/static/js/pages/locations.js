document.addEventListener("DOMContentLoaded", () => {
    // DELETE BUTTON
    document.querySelectorAll(".btn-delete").forEach(button => {
        button.addEventListener("click", async () => {
            const id = button.getAttribute("data-id");
            if (!id) return;

            const confirmed = confirm("Are you sure you want to delete this location?");
            if (!confirmed) return;

            try {
                const response = await fetch(`/api/locations/${id}`, {
                    method: "DELETE"
                });

                if (response.status === 204) {
                    alert("Location deleted successfully.");
                    window.location.reload();
                } else if (response.status === 403) {
                    alert("You do not have permission to delete this location.");
                } else if (response.status === 404) {
                    alert("Location not found.");
                } else {
                    alert("Failed to delete location. Please try again.");
                }
            } catch (err) {
                console.error("Delete failed", err);
                alert("An error occurred while deleting.");
            }
        });
    });

    function showToast(message, type = 'success') {
        const toastContainer = document.createElement('div');
        toastContainer.innerHTML = `
        <div class="toast show align-items-center text-white bg-${type} border-0 position-fixed top-50 start-50 translate-middle m-3" role="alert" aria-live="assertive" aria-atomic="true">
            <div class="d-flex">
                <div class="toast-body">
                    ${message}
                </div>
                <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
            </div>
        </div>
    `;
        document.body.appendChild(toastContainer);

        // Auto-remove after 5 seconds
        setTimeout(() => {
            toastContainer.remove();
        }, 5000);
    }

// EDIT/SAVE/CANCEL FUNCTIONALITY
    const cards = document.querySelectorAll('.location-card');

    cards.forEach(card => {
        const editBtn = card.querySelector('.btn-edit');
        const deleteBtn = card.querySelector('.btn-delete');
        const saveCancelWrapper = card.querySelector('.edit-controls');
        const saveBtn = card.querySelector('.btn-save');
        const cancelBtn = card.querySelector('.btn-cancel');
        const workshopNameEl = card.querySelector('.workshop-name');
        const workshopInput = card.querySelector('.workshop-name-input');

        editBtn.addEventListener('click', () => {
            workshopInput.value = workshopNameEl.textContent.trim();
            workshopNameEl.classList.add('d-none');
            workshopInput.classList.remove('d-none');
            editBtn.classList.add('d-none');
            deleteBtn.classList.add('d-none');
            saveCancelWrapper.classList.remove('d-none');
        });

        cancelBtn.addEventListener('click', () => {
            workshopNameEl.classList.remove('d-none');
            workshopInput.classList.add('d-none');
            editBtn.classList.remove('d-none');
            deleteBtn.classList.remove('d-none');
            saveCancelWrapper.classList.add('d-none');
        });

        saveBtn.addEventListener('click', async () => {
            const newName = workshopInput.value.trim();
            if (!newName) return;

            const locationId = deleteBtn.getAttribute('data-id');

            try {
                const response = await fetch(`api/locations/${locationId}/name`, {
                    method: 'PUT',
                    headers: {
                        'Accept': 'application/json',
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({workshopName: newName})
                });

                if (response.ok) {
                    workshopNameEl.textContent = newName;
                    workshopNameEl.classList.remove('d-none');
                    workshopInput.classList.add('d-none');
                    editBtn.classList.remove('d-none');
                    deleteBtn.classList.remove('d-none');
                    saveCancelWrapper.classList.add('d-none');
                    showToast('Location updated successfully!', 'success');
                } else if (response.status === 403) {
                    alert("You don't have permission to update.");
                } else {
                    alert("Failed to update workshop name.");
                }
            } catch (err) {
                console.error("Error updating workshop name:", err);
                alert("Network error.");
            }
        });
    });
});

document.addEventListener("DOMContentLoaded", () => {
    const searchInput = document.getElementById("locationSearch");
    const cards = document.querySelectorAll(".location-card");

    searchInput.addEventListener("input", () => {
        const searchValue = searchInput.value.toLowerCase().trim();

        cards.forEach(card => {
            const nameEl = card.querySelector(".workshop-name");
            const workshopName = nameEl.textContent.toLowerCase();

            if (workshopName.includes(searchValue)) {
                card.parentElement.style.display = "";
            } else {
                card.parentElement.style.display = "none";
            }
        });
    });
});