function markComplete(event) {
    const button = event.target;
    const testId = document.getElementById('testId').value;
    const url = button.getAttribute("data-url");

    button.disabled = true;
    button.innerHTML = '<span class="spinner-border spinner-border-sm" role="status" aria-hidden="true"></span> Processing...';

    fetch(url, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json',
            'Accept': 'application/json'
        },
    })
        .then(response => {
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            return response.json();
        })
        .then(data => {
            const row = button.closest('tr');
            const statusCell = row.querySelector('td:nth-child(2) span');

            statusCell.classList.remove('bg-warning');
            statusCell.classList.add('bg-success');
            statusCell.textContent = 'Completed';

            button.textContent = 'Completed';
            button.classList.remove('btn-primary');
            button.classList.add('btn-success');
            button.disabled = true;

            if (data.allChecksDone) {
                fetch(`/tests/${testId}/reload`)
                    .then(response => response.text())
                    .then(html => {
                        document.getElementById('page-reload').innerHTML = html;
                        loadVisualInspections(testId);
                        loadFunctionalOperations(testId)
                    });
            }
        })
        .catch(error => {
            button.disabled = false;
            button.innerHTML = 'Complete';
            console.error('Error:', error);
            alert('Failed to mark as completed. Please try again.');
        });
}