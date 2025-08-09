document.addEventListener('DOMContentLoaded', function () {

    document.body.style.opacity = 0;
    document.body.style.transition = 'opacity 0.7s';
    setTimeout(function () {
        document.body.style.opacity = 1;
    }, 50);


    document.getElementById('addSupplierBtn').onclick = function () {
        document.getElementById('addSupplierForm').style.display = 'block';
        this.style.display = 'none';
        document.getElementById('companyName').focus();
    };


    document.getElementById('cancelSupplierBtn').onclick = function () {
        document.getElementById('addSupplierForm').reset();
        document.getElementById('addSupplierForm').style.display = 'none';
        document.getElementById('addSupplierBtn').style.display = 'inline-block';
    };

    if (document.getElementById('addSupplierForm').style.display !== 'none') {
        document.getElementById('addSupplierBtn').style.display = 'none';
    }
});
