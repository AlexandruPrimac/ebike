document.getElementById('createTechnicianForm').addEventListener('submit', async function (e) {
    e.preventDefault();

    const technician = {
        username: document.getElementById('username').value,
        email: document.getElementById('email').value,
        firstName: document.getElementById('firstName').value,
        lastName: document.getElementById('lastName').value,
        password: document.getElementById('password').value
    };

    try {
        const response = await fetch('/api/technicians', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(technician)
        });

        const messageDiv = document.getElementById('message');

        if (response.ok) {
            messageDiv.innerHTML = '<div class="alert alert-success">Technician created successfully!</div>';
            document.getElementById('createTechnicianForm').reset();
        } else {
            const error = await response.text();
            messageDiv.innerHTML = `<div class="alert alert-danger">Error: ${error}</div>`;
        }
    } catch (err) {
        document.getElementById('message').innerHTML = `<div class="alert alert-danger">Unexpected error: ${err.message}</div>`;
    }
});