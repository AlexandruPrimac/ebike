document.addEventListener("DOMContentLoaded", function() {
    fetch('/api/tests/test-types')
        .then(response => response.json())
        .then(data => {
            const testTypesContainer = document.getElementById('testTypesContainer');
            data.forEach(plannedTest => {
                const checkbox = document.createElement('div');
                checkbox.classList.add('form-check');

                const input = document.createElement('input');
                input.type = 'checkbox';
                input.classList.add('form-check-input');
                input.name = 'plannedTests';
                input.value = plannedTest.uuid; // Use UUID as value for uniqueness

                const label = document.createElement('label');
                label.classList.add('form-check-label');
                label.textContent = `${plannedTest.testName} (${plannedTest.testDuration})`;

                checkbox.appendChild(input);
                checkbox.appendChild(label);
                testTypesContainer.appendChild(checkbox);
            });
        })
        .catch(error => console.error('Error loading planned tests:', error));
});
