function formatDate(dateString) {
    const options = {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit',
        hour12: false
    };
    const date = new Date(dateString);
    return date.toLocaleString('en-GB', options);
}

function initializeDateFormatting() {
    // Get date elements
    let createdAtElement = document.getElementById("createdAt");
    let updatedAtElement = document.getElementById("displayUpdatedAt");

    // Format and update the date fields
    if (createdAtElement) {
        createdAtElement.textContent = formatDate(createdAtElement.textContent);
    }
    if (updatedAtElement) {
        updatedAtElement.textContent = formatDate(updatedAtElement.textContent);
    }
}

// Initialize date formatting when DOM is loaded
document.addEventListener("DOMContentLoaded", initializeDateFormatting);

// Make functions available for other scripts
window.DateUtils = {
    formatDate,
    initializeDateFormatting
};