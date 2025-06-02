document.addEventListener("DOMContentLoaded", () => {
    console.log("Page loaded!");

    document.querySelectorAll(".faq-question").forEach((question) => {
        question.addEventListener("click", function () {
            const faqCard = this.parentElement; // Selects the whole card
            const answer = faqCard.querySelector(".faq-answer");
            const arrow = this.querySelector(".arrow");

            // Toggle the expanded class on card
            faqCard.classList.toggle("expanded");

            // Show/hide answer
            if (faqCard.classList.contains("expanded")) {
                answer.style.display = "block"; // Show answer
                arrow.style.transform = "rotate(180deg)"; // Rotate arrow
            } else {
                answer.style.display = "none"; // Hide answer
                arrow.style.transform = "rotate(0deg)"; // Reset arrow
            }
        });
    });
});


document.addEventListener("DOMContentLoaded", function () {
    const map = L.map('map').setView([50.8503, 4.3517], 8);

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        attribution: '&copy; OpenStreetMap contributors'
    }).addTo(map);

    const customIcon = L.icon({
        iconUrl: '/images/marker-icon.png',
        iconRetinaUrl: '/images/marker-icon-2x.png',
        shadowUrl: '/images/marker-shadow.png',
        iconSize: [25, 41],
        iconAnchor: [12, 41],
        popupAnchor: [1, -34],
        shadowSize: [41, 41]
    });

    const storeLocations = {
        antwerp: {
            coords: [51.2194, 4.4025],
            name: "Antwerp",
            address: "Nationalestraat 5, 2000 Antwerpen"
        },
        brussels: {
            coords: [50.8503, 4.3517],
            name: "Brussels",
            address: "Rue Neuve 123, 1000 Bruxelles"
        },
        ghent: {
            coords: [51.0543, 3.7174],
            name: "Gent",
            address: "Veldstraat 78, 9000 Gent"
        },
        mechelen: {
            coords: [51.0235, 4.4795],
            name: "Mechelen",
            address: "Hanswijkstraat 5, 2800 Mechelen"
        }
    };

    const markers = {};

    for (const key in storeLocations) {
        const loc = storeLocations[key];
        const marker = L.marker(loc.coords, { icon: customIcon })
            .addTo(map)
            .bindPopup(`<strong>${loc.name}</strong><br>${loc.address}`);
        markers[key] = marker;
    }

    window.focusOnLocation = function (city) {
        // Convert to lowercase to match storeLocations keys
        const normalizedCity = city.toLowerCase();

        if (storeLocations[normalizedCity]) {
            map.setView(storeLocations[normalizedCity].coords, 13);
            markers[normalizedCity].openPopup();
        } else {
            console.warn(`Location not found: ${city}`);
        }
    };
});