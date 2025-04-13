function startTest() {
    const testId = document.getElementById('testId').value;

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
                fetch(`/technician/tests/${testId}/reload`)
                    .then(response => response.text())
                    .then(html => {
                        document.getElementById('page-reload').innerHTML = html;
                    });
            } else {
                alert('Failed to start test.');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert('An error occurred while starting the test.');
        });
}
