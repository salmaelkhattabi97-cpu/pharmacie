// Confirmation avant toute action marquée data-confirmer (ex. suppression)
document.addEventListener('submit', (e) => {
    const message = e.target.dataset.confirmer;
    if (message && !confirm(message)) {
        e.preventDefault();
    }
});
