document.addEventListener('DOMContentLoaded', function() {
    const customerId = document.body.getAttribute('data-customer-id');
    fetch(`/api/customers/${customerId}/bikes`)
        .then(response => {
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            return response.json();
        })
        .then(bikes => {
            const bikesList = document.getElementById('bikes-list');
            if (bikes.length === 0) {
                bikesList.innerHTML = '<p>You have no bikes registered.</p>';
            } else {
                bikesList.innerHTML = bikes.map(bike => `
                    <div class="card mb-3">
                        <div class="card-body">
                            <h5 class="card-title">${bike.bikeName}</h5>
                            <p><strong>Frame Number:</strong> ${bike.frameNumber}</p>
                            <p><strong>Bike Size:</strong> ${bike.bikeSize}</p>
                            <p><strong>Odometer Reading:</strong> ${bike.odometerReading}</p>
                        </div>
                    </div>
                `).join('');
            }
        })
        .catch(error => {
            console.error('Error fetching bikes:', error);
            document.getElementById('bikes-list').innerHTML = '<p>Error loading bikes. Please try again later.</p>';
        });
});