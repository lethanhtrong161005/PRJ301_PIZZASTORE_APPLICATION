// Shopping Cart functionality
let cartItems = JSON.parse(localStorage.getItem('cartItems')) || [];
let cartCount = cartItems.length;

function updateCartBadge() {
    const cartBadge = document.querySelector('.cart-badge');
    if (cartBadge) {
        cartBadge.textContent = cartCount;
        if (cartCount > 0) {
            cartBadge.style.display = 'flex';
        } else {
            cartBadge.style.display = 'none';
        }
    }
}

function addToCart(pizza) {
    cartItems.push(pizza);
    cartCount = cartItems.length;
    localStorage.setItem('cartItems', JSON.stringify(cartItems));
    updateCartBadge();
    
    // Show notification
    showNotification(`${pizza.name} added to cart!`);
}

function showNotification(message) {
    const notification = document.createElement('div');
    notification.className = 'cart-notification';
    notification.textContent = message;
    document.body.appendChild(notification);
    
    setTimeout(() => {
        notification.remove();
    }, 3000);
}

document.addEventListener('DOMContentLoaded', function() {
    // Hiệu ứng fade-in cho body
    document.body.style.opacity = 0;
    document.body.style.transition = 'opacity 0.7s';
    setTimeout(function() {
        document.body.style.opacity = 1;
    }, 50);
    
    // Initialize cart badge
    updateCartBadge();
    
    // Hiệu ứng hover cho từng dòng bảng
    const tbody = document.getElementById('pizzaTableBody');
    if (tbody) {
        tbody.addEventListener('mouseover', function(e) {
            let tr = e.target.closest('tr');
            if (tr) tr.style.backgroundColor = '#f0f4fa';
        });
        tbody.addEventListener('mouseout', function(e) {
            let tr = e.target.closest('tr');
            if (tr) tr.style.backgroundColor = '';
        });
    }
    
    // Hiệu ứng nhấn nút Create New
    const createBtn = document.getElementById('createNewBtn');
    if (createBtn) {
        createBtn.addEventListener('mousedown', function() {
            createBtn.style.transform = 'scale(0.96)';
        });
        createBtn.addEventListener('mouseup', function() {
            createBtn.style.transform = '';
        });
        createBtn.addEventListener('mouseleave', function() {
            createBtn.style.transform = '';
        });
    }

    // Tab switching logic
    const tabs = document.querySelectorAll('#adminTabNav .nav-link');
    const tabContents = {
        product: document.getElementById('tab-content-product'),
        categories: document.getElementById('tab-content-categories'),
        suppliers: document.getElementById('tab-content-suppliers')
    };
    
    if (tabs.length > 0) {
        tabs.forEach(tab => {
            tab.addEventListener('click', function() {
                tabs.forEach(t => t.classList.remove('active'));
                tab.classList.add('active');
                Object.keys(tabContents).forEach(key => {
                    if (tabContents[key]) {
                        tabContents[key].style.display = (tab.dataset.tab === key) ? '' : 'none';
                    }
                });
            });
        });
    }
    
    // Hiệu ứng hover cho các nút action
    const actionButtons = document.querySelectorAll('.action-btns .btn');
    actionButtons.forEach(btn => {
        btn.addEventListener('mouseenter', function() {
            this.style.transform = 'translateY(-1px)';
            this.style.boxShadow = '0 2px 4px rgba(0,0,0,0.1)';
        });
        btn.addEventListener('mouseleave', function() {
            this.style.transform = '';
            this.style.boxShadow = '';
        });
    });
    
    // Hiệu ứng click cho các nút
    const allButtons = document.querySelectorAll('.btn');
    allButtons.forEach(btn => {
        btn.addEventListener('click', function() {
            this.style.transform = 'scale(0.95)';
            setTimeout(() => {
                this.style.transform = '';
            }, 150);
        });
    });
}); 