// Hiệu ứng fade-in khi vào trang

document.addEventListener('DOMContentLoaded', function() {
    setTimeout(function() {
        document.body.style.opacity = 1;
    }, 50);
    var deleteBtn = document.getElementById('deleteBtn');
    if (deleteBtn) {
        deleteBtn.addEventListener('click', function() {
            if (confirm('Are you sure you want to delete this pizza?')) {
                // Thực hiện xoá ở đây, ví dụ chuyển về admin.html
                window.location.href = 'admin.html';
            }
        });
    }
}); 