document.addEventListener("DOMContentLoaded", function () {
    // Get date elements
    let createdAtElement = document.getElementById("createdAt");
    let updatedAtElement = document.getElementById("displayUpdatedAt");

    // Function to format date
    function formatDate(dateString) {
        const options = {
            year: 'numeric',
            month: 'long',
            day: 'numeric',
            hour: '2-digit',
            minute: '2-digit',
            second: '2-digit',
            hour12: false
        };
        const date = new Date(dateString);
        return date.toLocaleString('en-GB', options);
    }

    // Format and update the date fields
    if (createdAtElement) {
        createdAtElement.textContent = formatDate(createdAtElement.textContent);
    }
    if (updatedAtElement) {
        updatedAtElement.textContent = formatDate(updatedAtElement.textContent);
    }
});

document.addEventListener('DOMContentLoaded', function () {
    const editBtn = document.getElementById('editProfileBtn');
    const cancelBtn = document.getElementById('cancelEditBtn');
    const saveBtn = document.getElementById('saveProfileBtn');
    const viewModeElements = document.querySelectorAll('.view-mode');
    const editModeElements = document.querySelectorAll('.edit-mode');
    const profileForm = document.getElementById('profileForm');

    // Original values for cancel functionality
    let originalValues = {};

    function formatDate(dateString) {
        const options = {
            year: 'numeric',
            month: 'long',
            day: 'numeric',
            hour: '2-digit',
            minute: '2-digit',
            second: '2-digit',
            hour12: false
        };
        const date = new Date(dateString);
        return date.toLocaleString('en-GB', options);
    }

    // Toggle between view and edit modes
    function toggleEditMode(enableEdit) {
        if (enableEdit) {
            // Store original values
            originalValues = {
                firstName: document.getElementById('editFirstName').value,
                lastName: document.getElementById('editLastName').value,
                email: document.getElementById('editEmail').value,
                username: document.getElementById('editUsername').value,
                password: document.getElementById('editPassword').value || null
            };

            // Switch to edit mode
            viewModeElements.forEach(el => el.classList.add('d-none'));
            editModeElements.forEach(el => el.classList.remove('d-none'));
            editBtn.classList.add('d-none');
        } else {
            // Switch to view mode
            viewModeElements.forEach(el => el.classList.remove('d-none'));
            editModeElements.forEach(el => el.classList.add('d-none'));
            editBtn.classList.remove('d-none');
        }
    }

    // Edit button click handler
    editBtn.addEventListener('click', function () {
        toggleEditMode(true);
    });

    // Cancel button click handler
    cancelBtn.addEventListener('click', function () {
        // Restore original values
        document.getElementById('editFirstName').value = originalValues.firstName;
        document.getElementById('editLastName').value = originalValues.lastName;
        document.getElementById('editEmail').value = originalValues.email;
        document.getElementById('editUsername').value = originalValues.username;

        toggleEditMode(false);
    });

    // Save button click handler
    saveBtn.addEventListener('click', async function () {
        const userId = document.body.getAttribute('data-customer-id');
        const updatedData = {
            firstName: document.getElementById('editFirstName').value,
            lastName: document.getElementById('editLastName').value,
            email: document.getElementById('editEmail').value,
            username: document.getElementById('editUsername').value,
            password: document.getElementById("editPassword").value
        };

        try {
            // Show loading state
            saveBtn.innerHTML = '<i class="fas fa-spinner fa-spin me-1"></i> Saving...';
            saveBtn.disabled = true;

            // Send PATCH request to your API endpoint
            const response = await fetch(`/api/customers/${userId}`, {
                method: 'PATCH',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(updatedData)
            });

            if (response.ok) {
                const updatedCustomer = await response.json();

                // Update view with new data
                document.getElementById('displayName').textContent =
                    `${updatedCustomer.firstName} ${updatedCustomer.lastName}`;
                document.getElementById('displayEmail').textContent = updatedCustomer.email;
                document.getElementById('displayUsername').textContent = updatedCustomer.username;
                document.getElementById('avatarInitials').textContent =
                    `${updatedCustomer.firstName.substring(0, 1)}${updatedCustomer.lastName.substring(0, 1)}`;

                // Update "Last Updated" with the current timestamp
                const updatedAtElement = document.getElementById('displayUpdatedAt');
                if (updatedAtElement) {
                    updatedAtElement.textContent = formatDate(new Date().toLocaleString());
                }

                // Show success message
                showToast('Profile updated successfully!', 'success');

                // Switch back to view mode
                toggleEditMode(false);
            } else {
                const error = await response.json();
                throw new Error(error.message || 'Failed to update profile');
            }
        } catch (error) {
            console.error('Error updating profile:', error);
            showToast(error.message || 'Error updating profile', 'danger');
        } finally {
            saveBtn.innerHTML = '<i class="fas fa-save me-1"></i> Save Changes';
            saveBtn.disabled = false;
        }
    });

    // Helper function to show toast notifications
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
});

document.getElementById("editProfileBtn").addEventListener("click", function () {
    document.querySelectorAll(".view-mode").forEach(function (el) {
        el.classList.add("d-none");
    });
    document.querySelectorAll(".edit-mode").forEach(function (el) {
        el.classList.remove("d-none");
    });
});

document.getElementById("cancelEditBtn").addEventListener("click", function () {
    document.querySelectorAll(".edit-mode").forEach(function (el) {
        el.classList.add("d-none");
    });
    document.querySelectorAll(".view-mode").forEach(function (el) {
        el.classList.remove("d-none");
    });
});
