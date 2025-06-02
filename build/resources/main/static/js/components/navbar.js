function loadNavbar() {
    fetch('navbar.html')
        .then(response => response.text())
        .then(data => {
            document.getElementById('navbar-container').innerHTML = data;
            initializeNavbar(); // Initialize after loading
        })
        .catch(error => console.error('Error loading navbar:', error));
}

function initializeNavbar() {
    // Initialize Bootstrap dropdowns
    const dropdowns = [].slice.call(document.querySelectorAll('.dropdown-toggle'));
    dropdowns.forEach(function (dropdownToggle) {
        new bootstrap.Dropdown(dropdownToggle);
    });

    // Prevent default behavior for dropdown toggles
    document.querySelectorAll('.dropdown-toggle').forEach(toggle => {
        toggle.addEventListener('click', function(e) {
            e.preventDefault();
        });
    });

    // Scroll behavior
    const navbar = document.querySelector(".navbar");
    if (navbar) {
        window.addEventListener("scroll", function () {
            if (window.scrollY > 50) {
                navbar.classList.add("scrolled");
            } else {
                navbar.classList.remove("scrolled");
            }
        });
    }
}

document.addEventListener("DOMContentLoaded", function () {
    loadNavbar();
});