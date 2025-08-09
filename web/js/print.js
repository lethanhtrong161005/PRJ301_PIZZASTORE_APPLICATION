function printOrder() {
    const content = document.getElementById("orderContent").innerHTML;
    const printWindow = window.open("", "", "width=900,height=700");
    printWindow.document.write(`
        <html>
        <head>
            <title>Print Order</title>
            <link rel="stylesheet" href="${location.origin + '<%= request.getContextPath() %>'}/css/print.css" type="text/css" media="print">
            <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
        </head>
        <body onload="window.print(); window.close();">
            ${content}
        </body>
        </html>
    `);
    printWindow.document.close();
}