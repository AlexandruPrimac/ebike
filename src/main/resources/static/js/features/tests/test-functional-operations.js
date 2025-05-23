document.addEventListener('DOMContentLoaded', function() {
    const testId = document.getElementById('testId').value;
    if (testId) {
        loadFunctionalOperations(testId);
    } else {
        console.error('Test ID not found');
    }
});

function loadFunctionalOperations(testId) {
    fetch(`/api/tests/${testId}/operations`)
        .then(response => response.json())
        .then(data => {
            const tableBody = document.getElementById('functionalOperationsTable');
            tableBody.innerHTML = '';

            data.forEach(operation => {
                const row = document.createElement('tr');

                // Operation Name
                const nameCell = document.createElement('td');
                nameCell.textContent = operation.operationName;
                row.appendChild(nameCell);

                // Status Selection
                const statusCell = document.createElement('td');
                const container = document.createElement('div');
                container.className = 'btn-group btn-group-sm';
                container.setAttribute('role', 'group');

                const statusOptions = [
                    {value: 'YES', label: 'Yes'},
                    {value: 'NO', label: 'No'},
                    {value: 'NOT_APPLICABLE', label: 'N/A'}
                ];

                statusOptions.forEach(option => {
                    const btn = document.createElement('button');
                    btn.type = 'button';
                    btn.className = `btn btn-outline-secondary ${operation.functionStatus === option.value ? 'active' : ''}`;
                    btn.textContent = option.label;
                    btn.dataset.value = option.value;
                    btn.dataset.operationId = operation.uuid;
                    btn.addEventListener('click', function() {
                        container.querySelectorAll('.btn').forEach(b => b.classList.remove('active'));
                        this.classList.add('active');
                        // Update status
                        updateOperationStatus(this.dataset.operationId, this.dataset.value);
                    });
                    container.appendChild(btn);
                });

                statusCell.appendChild(container);
                row.appendChild(statusCell);
                tableBody.appendChild(row);
            });
        })
        .catch(error => console.error('Error loading functional operations:', error));
}

function updateOperationStatus(operationId, status) {
    fetch(`/api/tests/${operationId}/operations/status?status=${status}`, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json'
        }
    })
        .catch(error => {
            console.error('Error updating operation status:', error);
        });
}