document.addEventListener("DOMContentLoaded", function () {
    const gearSystemSelect = document.getElementById("gearSystem");
    const selectedGearSystemUuid = gearSystemSelect.getAttribute("data-selected-gear-system-id");

    fetch('/api/bikes/gear-systems')
        .then(response => response.json())
        .then(data => {
            data.forEach(gearSystem => {
                const option = document.createElement("option");
                option.value = gearSystem.uuid;
                option.textContent = `${gearSystem.gearName} - ${gearSystem.gearType} (${gearSystem.frontGears} * ${gearSystem.backGears})`;

                if (gearSystem.uuid === selectedGearSystemUuid) {
                    option.selected = true;
                }

                gearSystemSelect.appendChild(option);
            });
        })
        .catch(error => {
            console.error("Error fetching motors:", error);
            alert("Failed to load motors.");
        });
});
