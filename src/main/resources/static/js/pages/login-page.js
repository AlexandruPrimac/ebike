document.addEventListener("DOMContentLoaded", function () {
    // Password Toggle Functionality
    const passwordInput = document.getElementById("password");
    const passwordToggle = document.querySelector(".password-toggle");

    if (passwordToggle) {
        passwordToggle.addEventListener("click", function () {
            if (passwordInput.type === "password") {
                passwordInput.type = "text";
                this.classList.remove("fa-eye-slash");
                this.classList.add("fa-eye");
            } else {
                passwordInput.type = "password";
                this.classList.remove("fa-eye");
                this.classList.add("fa-eye-slash");
            }
        });
    }

    // Auto-Dismiss Alerts after 4 seconds
    const alerts = document.querySelectorAll(".alert");
    alerts.forEach(alert => {
        setTimeout(() => {
            alert.classList.add("fade");
            setTimeout(() => alert.remove(), 500);
        }, 4000);
    });

    // Form Validation - Prevent Empty Submissions
    const loginForm = document.querySelector("form");
    if (loginForm) {
        loginForm.addEventListener("submit", function (e) {
            const username = document.getElementById("username").value.trim();
            const password = passwordInput.value.trim();

            if (username === "" || password === "") {
                e.preventDefault();
                alert("Please fill in all fields.");
            }
        });
    }

    // Remember Username (Optional)
    const usernameInput = document.getElementById("username");
    if (usernameInput) {
        // Load stored username if available
        if (localStorage.getItem("savedUsername")) {
            usernameInput.value = localStorage.getItem("savedUsername");
        }

        // Save username on input change
        usernameInput.addEventListener("input", function () {
            localStorage.setItem("savedUsername", this.value);
        });
    }
});
