document.addEventListener('DOMContentLoaded', function () {
    const POLL_INTERVAL = 5000;
    const testId = document.getElementById('testId').value;

    const pollingMap = new Map();

    function startPollingForStartedTests() {
        const testUuids = document.querySelectorAll('.test-uuid');

        testUuids.forEach((uuidInput) => {
            const testUuid = uuidInput.value;

            if (pollingMap.has(testUuid)) return;

            const badge = uuidInput.closest('tr').querySelector('.test-status');

            if (!badge || badge.dataset.status !== "STARTED") {
                return;
            }

            const intervalId = setInterval(async () => {
                try {
                    console.log('Checking Status for: ', testUuid);

                    const response = await fetch(`/api/test-bench/${testUuid}`, {
                        method: 'GET',
                        headers: {
                            'Content-Type': 'application/json'
                        }
                    });

                    const data = await response.json();
                    console.log(`Test ${testUuid} status:`, data.status);

                    if (data.status === "COMPLETED") {
                        console.log("Test Completed!");
                        const html = await (await fetch(`/tests/${testId}/reload`)).text();
                        document.getElementById('page-reload').innerHTML = html;

                        clearInterval(intervalId);
                        pollingMap.delete(testUuid);

                        loadVisualInspections(testId);
                        loadFunctionalOperations(testId)
                    }
                } catch (error) {
                    console.error(`Error checking status for ${testUuid}:`, error);
                }
            }, POLL_INTERVAL);

            pollingMap.set(testUuid, intervalId);
        });
    }

    startPollingForStartedTests();

    setInterval(startPollingForStartedTests, POLL_INTERVAL);
});
