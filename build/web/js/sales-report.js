document.addEventListener('DOMContentLoaded', function() {
    document.body.style.opacity = 0;
    document.body.style.transition = 'opacity 0.7s';
    setTimeout(function() {
        document.body.style.opacity = 1;
    }, 50);
}); 