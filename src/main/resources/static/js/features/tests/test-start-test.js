function startTest() {
    const testId = document.getElementById('testId').value;

    // Using template literals correctly for the URL
    const url = `/api/tests/${testId}/start`;

    fetch(url, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json',
        },
    })
        .then(response => response.json())
        .then(data => {
            if (data) {
                document.getElementById('startTestBtn').style.display = 'none';

                const statusBadge = document.querySelector('.status-badge');

                statusBadge.textContent = data;
                statusBadge.classList.remove('bg-info', 'bg-success', 'bg-warning');

                if (data === 'PRE_TEST') {
                    statusBadge.classList.add('bg-warning');
                } else if (data === 'COMPLETED') {
                    statusBadge.classList.add('bg-success');
                } else {
                    statusBadge.classList.add('bg-info');
                }
            } else {
                alert('Failed to start test.');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert('An error occurred while starting the test.');
        });
}
