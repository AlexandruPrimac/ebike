document.addEventListener('DOMContentLoaded', function() {
    // Find all promote buttons
    const promoteButtons = document.querySelectorAll('.promote-btn');

    // Add click event listener to each button
    promoteButtons.forEach(button => {
        button.addEventListener('click', function() {
            const technicianId = this.getAttribute('data-id');
            promoteTechnician(technicianId);
        });
    });

    // Function to promote technician
    function promoteTechnician(uuid) {
        // Create request body with technician ID
        const requestBody = {};

        fetch(`/api/admin-technician/${uuid}/promote`, {
            method: 'PATCH',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(requestBody)
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error(`Failed to promote technician (Status: ${response.status})`);
                }
                return response.json();
            })
            .then(data => {
                // Show success message
                showAlert('success', `Successfully promoted ${data.username} to Admin!`);

                document.getElementById(`row-${uuid}`).remove();
            })
            .catch(error => {
                console.error('Error:', error);
                showAlert('danger', 'Failed to promote technician: ' + error.message);
            });
    }

    // Function to show alerts
    function showAlert(type, message) {
        const alertContainer = document.getElementById('alert-container');
        const alertHtml = `
            <div class="alert alert-${type} alert-dismissible fade show" role="alert">
                ${message}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        `;
        alertContainer.innerHTML = alertHtml;
    }
});