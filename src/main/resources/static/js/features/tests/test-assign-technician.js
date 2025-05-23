function testAssignTechnician(event) {
    const button = event.currentTarget;
    const testId = button.getAttribute("data-test-id");
    const technicianId = button.getAttribute("data-technician-id");
    const technicianFirstName = button.getAttribute("data-technician-first-name");
    const technicianLastName = button.getAttribute("data-technician-last-name");
    const url = `/api/tests/${testId}/assign/${technicianId}`;

    button.disabled = true;
    button.innerHTML = '<span class="spinner-border spinner-border-sm" role="status" aria-hidden="true"></span> Assigning...';

    fetch(url, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json',
        },
    })
        .then(async response => {
            if (response.ok) {
                const data = await response.json();
                const container = button.closest('.badge-container');

                container.innerHTML = `
                <span class="badge bg-success">${technicianFirstName + " " + technicianLastName}</span>`;

                fetch(`/tests/${testId}/reload`)
                    .then(response => response.text())
                    .then(html => {
                        document.getElementById('page-reload').innerHTML = html;
                        loadVisualInspections(testId);
                        loadFunctionalOperations(testId)
                    });
            } else {
                throw new Error('Assignment failed');
            }
        })
        .catch(error => {
            button.disabled = false;
            button.innerHTML = 'Assign to me';
            console.error('Error:', error);
            alert('Failed to assign test. Please try again.');
        });
}

window.testAssignTechnician = testAssignTechnician;