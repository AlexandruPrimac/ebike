window.addEventListener("load", function () {
    const footer = document.querySelector('.footer');
    footer.style.opacity = 0;
    footer.style.transition = 'opacity 2s ease';
    setTimeout(function () {
        footer.style.opacity = 1;
    }, 100);
});
