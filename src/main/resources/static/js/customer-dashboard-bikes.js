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
                    <div class="col-12 col-md-6">
                        <div class="card bike-card shadow-lg border-0 rounded-4 overflow-hidden">
                            <div class="card-header text-white text-center fw-bold" style="background: linear-gradient(135deg, #007bff, #6610f2);">
                                ${bike.bikeName}
                            </div>
                            <div class="card-body">
                                <p class="card-text"><strong>Frame Number:</strong> ${bike.frameNumber}</p>
                                <p class="card-text"><strong>Size:</strong> ${bike.bikeSize}</p>
                                <p class="card-text"><strong>Odometer:</strong> ${bike.odometerReading} km</p>
                                <p class="card-text text-muted"><strong>Last Tested:</strong> March 2024</p>
                                <div class="text-center mt-3">
                                    <a class="btn btn-outline-primary">View Details</a>
                                </div>
                            </div>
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