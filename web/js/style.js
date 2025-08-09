function encodeSearchForm() {
    const name = document.getElementById("searchName").value;
    const min = document.getElementById("minPrice").value;
    const max = document.getElementById("maxPrice").value;

    const encode = (str) => btoa(unescape(encodeURIComponent(str)));

    document.getElementById("encodedName").value = encode(name);
    document.getElementById("encodedMin").value = encode(min);
    document.getElementById("encodedMax").value = encode(max);

    return true;
}

function encodeSearchOrderForm() {
    const orderId = document.getElementById("orderId").value;
    const status = document.getElementById("statusFilter").value;

    const encode = (str) => btoa(unescape(encodeURIComponent(str)));

    document.getElementById("encodedOrderId").value = encode(orderId);
    document.getElementById("encodedStatus").value = encode(status);

    return true;
}

