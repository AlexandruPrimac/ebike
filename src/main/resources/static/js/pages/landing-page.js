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
