function markComplete(event) {
    const button = event.target;
    const testCheckId = button.getAttribute("data-id");
    const url = button.getAttribute("data-url");

    button.disabled = true;

    fetch(url, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json',
        },
    })
        .then(response => {
            if (response.ok) {
                const row = button.closest('tr');
                const statusCell = row.querySelector('td:nth-child(2) span');
                statusCell.classList.remove('bg-warning');
                statusCell.classList.add('bg-success');
                statusCell.textContent = 'Completed';
                button.textContent = 'Completed';
                button.classList.remove('btn-primary');
                button.classList.add('btn-success');
                button.disabled = true;
            } else {
                button.disabled = false;
                alert('Failed to mark as completed');
            }
        })
        .catch(error => {
            // Handle errors
            button.disabled = false;
            console.error('Error:', error);
            alert('Failed to mark as completed');
        });
}
