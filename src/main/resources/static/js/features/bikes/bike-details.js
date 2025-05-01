document.addEventListener("DOMContentLoaded", function () {

    // Safely get the base URL for the View button
    const baseUrlElement = document.querySelector("#bikeBaseUrl");
    if (!baseUrlElement) {
        console.error("Error: bikeBaseUrl element not found.");
        return;
    }

    // Smooth hover effect on cards
    document.querySelectorAll('.card').forEach(card => {
        card.addEventListener('mouseenter', () => {
            card.style.transform = "translateY(-5px)";
            card.style.boxShadow = "8px 8px 18px rgba(0, 0, 0, 0.15), -8px -8px 18px rgba(255, 255, 255, 0.9)";
        });
        card.addEventListener('mouseleave', () => {
            card.style.transform = "translateY(0)";
            card.style.boxShadow = "6px 6px 15px rgba(0, 0, 0, 0.1), -6px -6px 15px rgba(255, 255, 255, 0.8)";
        });
    });

    // Delete Confirmation with SweetAlert2
    const deleteButton = document.querySelector("#bikeFormDelete button");
    if (deleteButton) {
        deleteButton.addEventListener("click", function (event) {
            event.preventDefault(); // Prevent form submission

            Swal.fire({
                title: "Are you sure?",
                text: "This action cannot be undone!",
                icon: "warning",
                showCancelButton: true,
                confirmButtonColor: "#dc3545",
                cancelButtonColor: "#6c757d",
                confirmButtonText: "Yes, delete it!",
            }).then((result) => {
                if (result.isConfirmed) {
                    document.querySelector("#bikeFormDelete").submit();
                }
            });
        });
    }
});


