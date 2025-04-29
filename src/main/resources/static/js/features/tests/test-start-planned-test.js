document.addEventListener('DOMContentLoaded', function() {
    const testId = document.getElementById('testId').value;


    document.querySelectorAll('[id^="startbtn-"]').forEach(button => {

        button.addEventListener('click', function(e) {
            e.preventDefault();
            const planedTestId = this.id.replace('startbtn-', '');
            const testName = this.closest('tr').querySelector('td:first-child').textContent.trim();

            if (confirm(`Are you sure you want to start the test: ${testName}?`)) {
                startPlannedTest(this, planedTestId, testId);
            }
        });
    });
});

async function startPlannedTest(button, planedTestId, testId) {
    try {
        console.log('Starting test with UUID:', planedTestId);

        const response = await fetch(`/api/test-bench/${planedTestId}`, {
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
        fetch(`/technician/tests/${testId}/reload`)
            .then(response => response.text())
            .then(html => {
                document.getElementById('page-reload').innerHTML = html;
            });

        return result;

    } catch (error) {
        console.error('Test Error:', error);

        alert(`Failed to start test: ${error.message}`);

        throw error;
    }
}