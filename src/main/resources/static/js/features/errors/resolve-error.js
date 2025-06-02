document.addEventListener('DOMContentLoaded', () => {
    const resolveBtn = document.getElementById('resolve-btn');
    if (!resolveBtn) return;

    resolveBtn.addEventListener('click', async () => {
        const errorId = resolveBtn.getAttribute('data-id');

        resolveBtn.disabled = true;
        resolveBtn.innerHTML = `<i class="fas fa-spinner fa-spin"></i> Resolving...`;

        try {
            const response = await fetch(`/api/error-logs/${errorId}/resolve`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'Accept': 'application/json'
                }
            });

            if (response.ok) {
                // Replace the button with a success badge
                const badge = document.createElement('span');
                badge.className = 'badge bg-success p-2';
                badge.innerHTML = '<i class="fas fa-check-circle"></i> Resolved';

                resolveBtn.parentElement.replaceChild(badge, resolveBtn);
            } else {
                throw new Error(`HTTP error ${response.status}`);
            }

        } catch (err) {
            console.error('Request error:', err);
            alert('Something went wrong while marking the error as resolved.');
            resolveBtn.disabled = false;
            resolveBtn.innerHTML = `<i class="fas fa-check-circle"></i> Mark as Resolved`;
        }
    });
});