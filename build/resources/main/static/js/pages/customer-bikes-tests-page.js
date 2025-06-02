const bikeId = document.body.getAttribute('data-bike-id');

if (!bikeId) {
    console.error('Bike ID not found in the page data.');
} else {
    fetch(`/api/customer-bikes/${bikeId}/reports`)
        .then(response => response.json())
        .then(data => {
            const tableBody = document.getElementById('testTableBody');

            if (data.length === 0) {
                tableBody.innerHTML = '<tr><td colspan="2" class="text-center">No reports available</td></tr>';
                return;
            }

            data.forEach(test => {
                const row = document.createElement('tr');
                row.innerHTML = `
                    <td><a href="/reports/${test.uuid}" class="text-primary">${test.uuid}</a></td>
                    <td>${new Intl.DateTimeFormat('en-US', {
                    year: 'numeric',
                    month: 'short',
                    day: 'numeric',
                    hour: '2-digit',
                    minute: '2-digit'
                }).format(new Date(test.updatedAt))}</td>
                `;
                tableBody.appendChild(row);
            });
        })
        .catch(error => {
            console.error('Error fetching tests:', error);
        });
}
