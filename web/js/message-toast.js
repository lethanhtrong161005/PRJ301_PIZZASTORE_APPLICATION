setTimeout(function () {
    const toast = document.getElementById("alert-toast");
    if (toast) {
        toast.style.transition = "opacity 0.3s ease";
        toast.style.opacity = "0";
        setTimeout(() => toast.remove(), 300);
    }
}, 2500); 