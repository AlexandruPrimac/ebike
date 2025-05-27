document.addEventListener('DOMContentLoaded', () => {
    const resolveBtn = document.getElementById('resolve-btn');
    if (!resolveBtn) return;

    resolveBtn.addEventListener('click', async () => {
        const errorId = resolveBtn.getAttribute('data-id');
        const csrfMeta = document.querySelector('meta[name="_csrf"]');
        const csrfToken = csrfMeta ? csrfMeta.content : null;

        if (!csrfToken) {
            console.error('CSRF token not found.');
            alert('CSRF token missing. Action cannot be completed.');
            return;
        }

        resolveBtn.disabled = true;
        resolveBtn.innerHTML = `<i class="fas fa-spinner fa-spin"></i> Resolving...`;

        try {
            const response = await fetch(`/errorlog/${errorId}/resolve`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'X-CSRF-TOKEN': csrfToken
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