let testId;

document.addEventListener('DOMContentLoaded', function() {
    testId = document.getElementById('testId')?.value;

    setupEventDelegation();
});

function setupEventDelegation() {
    document.addEventListener('click', function(e) {
        const button = e.target.closest('[id^="startbtn-"]');

        if (button) {
            e.preventDefault();
            const plannedTestId = button.id.replace('startbtn-', '');
            const testName = button.closest('tr').querySelector('td:first-child').textContent.trim();

            console.log("Clicked Button with ID:", plannedTestId);

            if (confirm(`Are you sure you want to start the test: ${testName}?`)) {
                startPlannedTest(button, plannedTestId, testId);
            }
        }
    });
}

async function startPlannedTest(button, plannedTestId, testId) {
    try {
        console.log('Starting test with UUID:', plannedTestId);

        const response = await fetch(`/api/test-bench/${plannedTestId}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
        });

        if (!response.ok) {
            const errorData = await response.json().catch(() => ({}));
            throw new Error(
                `Test failed: ${response.status} ${response.statusText}\n` +
                `${errorData.message || 'No additional error details'}`
            );
        }

        const result = await response.json();
        console.log('Test started successfully:', result);

        fetch(`/tests/${testId}/reload`)
            .then(response => response.text())
            .then(html => {
                document.getElementById('page-reload').innerHTML = html;
                loadVisualInspections(testId);
                loadFunctionalOperations(testId)
            });

        return result;

    } catch (error) {
        console.error('Test Error:', error);
        alert(`Failed to start test: ${error.message}`);
        throw error;
    }
}