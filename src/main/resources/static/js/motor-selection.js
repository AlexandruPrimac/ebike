document.addEventListener("DOMContentLoaded", function () {
    const MotorSelect = document.getElementById("motorModel");
    const selectedMotorUuid = MotorSelect.getAttribute("data-selected-motor");


    fetch('/api/bikes/motors')
        .then(response => response.json())
        .then(data => {
            data.forEach(motor => {
                const option = document.createElement("option");
                option.value = motor.uuid;
                option.textContent = `${motor.motorType} (${motor.maxMotorPower})`;

                if (motor.uuid === selectedMotorUuid) {
                    option.selected = true;
                }

                MotorSelect.appendChild(option);
            });
        })
        .catch(error => {
            console.error("Error fetching bike models:", error);
            alert("Failed to load bike models.");
        });
});
