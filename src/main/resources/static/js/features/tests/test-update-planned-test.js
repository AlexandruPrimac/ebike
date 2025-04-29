document.addEventListener('DOMContentLoaded', function() {
    const testId = document.getElementById('testId').value;

    const POLL_INTERVAL = 5000;
    const STARTED_STATUS = 'STARTED';

    // Function to refresh the status of a single test
    async function refreshTestStatus(testUuid) {
        try {
            const response = await fetch(`/api/tests/${testUuid}`);
            if (!response.ok) throw new Error('Network response was not ok');

            const data = await response.json();
            console.log('Test status:', data.state);

            if (data.state === "COMPLETED") {
                fetch(`/technician/tests/${testId}/reload`)
                    .then(response => response.text())
                    .then(html => {
                        document.getElementById('page-reload').innerHTML = html;
                    });
            }
        } catch (error) {
            console.error('Error refreshing test status:', error);
        }
    }

    // Find all started tests and set up polling
    function pollStartedTests() {
        const startedTests = document.querySelectorAll('span.badge.bg-primary');


        startedTests.forEach(badge => {
            const row = badge.closest('tr');
            const testUuid = row.querySelector('td:first-child').textContent.trim();

            // Set up interval for each started test
            setInterval(() => refreshTestStatus(testUuid), POLL_INTERVAL);
            console.log("Test with id: " + testUuid + " started!")
        });
    }

    // Initial setup
    pollStartedTests();
});