document.addEventListener('DOMContentLoaded', function() {
    const testId = document.getElementById('testId').value;
    if (testId) {
        loadVisualInspections(testId);
    } else {
        console.error('Test ID not found');
    }
});

function loadVisualInspections(testId) {
    fetch(`/api/tests/${testId}/inspections`)
        .then(response => response.json())
        .then(data => {
            const tableBody = document.getElementById('visualInspectionsTable');
            tableBody.innerHTML = '';

            data.forEach(inspection => {
                const row = document.createElement('tr');

                // Inspection Name
                const nameCell = document.createElement('td');
                nameCell.textContent = inspection.visualInspectionName;
                row.appendChild(nameCell);

                // Condition Selection
                const conditionCell = document.createElement('td');
                const container = document.createElement('div');
                container.className = 'btn-group btn-group-sm';
                container.setAttribute('role', 'group');

                const conditions = [
                    {value: 'VERY_POOR', label: 'Very Poor'},
                    {value: 'POOR', label: 'Poor'},
                    {value: 'NEUTRAL', label: 'Neutral'},
                    {value: 'GOOD', label: 'Good'},
                    {value: 'GOOD_AS_NEW', label: 'Good as New'},
                    {value: 'NOT_APPLICABLE', label: 'N/A'}
                ];

                conditions.forEach(condition => {
                    const btn = document.createElement('button');
                    btn.type = 'button';
                    btn.className = `btn btn-outline-secondary ${inspection.conditionStatus === condition.value ? 'active' : ''}`;
                    btn.textContent = condition.label;
                    btn.dataset.value = condition.value;
                    btn.dataset.inspectionId = inspection.uuid;
                    btn.addEventListener('click', function() {
                        // Remove active class from all buttons in group
                        container.querySelectorAll('.btn').forEach(b => b.classList.remove('active'));
                        // Add active class to clicked button
                        this.classList.add('active');
                        // Update status
                        updateInspectionStatus(this.dataset.inspectionId, this.dataset.value);
                    });
                    container.appendChild(btn);
                });

                conditionCell.appendChild(container);
                row.appendChild(conditionCell);
                tableBody.appendChild(row);
            });
        })
        .catch(error => console.error('Error loading visual inspections:', error));
}

function updateInspectionStatus(inspectionId, status) {
    fetch(`/api/tests/${inspectionId}/inspections/status?status=${status}`, {
        method: 'PATCH'
    })
        .catch(error => console.error('Error updating status:', error));
}