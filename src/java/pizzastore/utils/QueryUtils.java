package pizzastore.utils;

public interface QueryUtils {

    /**
     * Query in table Accounts
     */
    public final String FIND_BY_USERNAME
            = "SELECT * FROM Accounts WHERE UserName = ?";

    public final String EXISTS_BY_EMAIL
            = "SELECT 1 FROM Accounts WHERE Email = ?";

    public final String ADD_ACCOUNT
            = "INSERT INTO Accounts (UserName, Password, FullName, Email, Phone, Address, Type, Status) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    /**
     * Query in table Products;
     */
    public final String FIND_ALL_PRODUCTS_WITH_FULL_INFO
            = "SELECT "
            + "    p.ProductID, p.ProductName, p.QuantityPerUnit, p.UnitPrice, "
            + "    p.ProductImage, p.Description, p.IsPizzaOfTheWeek, p.Status AS ProductStatus, "
            + "    p.CreatedAt AS ProductCreatedAt, p.UpdatedAt AS ProductUpdatedAt, "
            + "    c.CategoryID, c.CategoryName, c.Description AS CategoryDescription, c.Status AS CategoryStatus, "
            + "    s.SupplierID, s.CompanyName, s.Address AS SupplierAddress, s.Phone AS SupplierPhone, s.Status AS SupplierStatus "
            + "FROM Products p "
            + "JOIN Categories c ON p.CategoryID = c.CategoryID "
            + "JOIN Suppliers s ON p.SupplierID = s.SupplierID ";

    public final String FIND_PRODUCT_BY_ID
            = "SELECT "
            + "    p.ProductID, p.ProductName, p.QuantityPerUnit, p.UnitPrice, "
            + "    p.ProductImage, p.Description, p.IsPizzaOfTheWeek, "
            + "    p.Status AS ProductStatus, p.CreatedAt AS ProductCreatedAt, p.UpdatedAt AS ProductUpdatedAt, "
            + "    c.CategoryID, c.CategoryName, c.Description AS CategoryDescription, c.Status AS CategoryStatus, "
            + "    s.SupplierID, s.CompanyName, s.Address AS SupplierAddress, s.Phone AS SupplierPhone, s.Status AS SupplierStatus "
            + "FROM Products p "
            + "JOIN Categories c ON p.CategoryID = c.CategoryID "
            + "JOIN Suppliers s ON p.SupplierID = s.SupplierID "
            + "WHERE p.ProductID = ?";

    public final String FIND_PRODUCTS_BY_CATEGORY_ID
            = "SELECT "
            + "    p.ProductID, p.ProductName, p.QuantityPerUnit, p.UnitPrice, "
            + "    p.ProductImage, p.Description, p.IsPizzaOfTheWeek, "
            + "    p.Status AS ProductStatus, p.CreatedAt AS ProductCreatedAt, p.UpdatedAt AS ProductUpdatedAt, "
            + "    c.CategoryID, c.CategoryName, c.Description AS CategoryDescription, c.Status AS CategoryStatus, "
            + "    s.SupplierID, s.CompanyName, s.Address AS SupplierAddress, s.Phone AS SupplierPhone, s.Status AS SupplierStatus "
            + "FROM Products p "
            + "JOIN Categories c ON p.CategoryID = c.CategoryID "
            + "JOIN Suppliers s ON p.SupplierID = s.SupplierID "
            + "WHERE p.CategoryID = ?";

    public final String DELETE_PRODUCT_BY_ID
            = "UPDATE Products SET Status = 0, UpdatedAt = GETDATE() WHERE ProductID = ?";

    public final String ADD_PRODUCT
            = "INSERT INTO Products ("
            + "ProductName, SupplierID, CategoryID, QuantityPerUnit, UnitPrice, "
            + "ProductImage, Description, IsPizzaOfTheWeek, Status, CreatedAt, UpdatedAt"
            + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public final String UPDATE_PRODUCT
            = "UPDATE Products SET ProductName=?, SupplierID=?, CategoryID=?, QuantityPerUnit=?, "
            + "UnitPrice=?, ProductImage=?, Description=?, IsPizzaOfTheWeek=?, Status=?, UpdatedAt=? WHERE ProductID=?";

    /**
     * Query in table OrderDetail;
     */
    public final String COUNT_ORDER_DETAILS_BY_PRODUCT_ID
            = "SELECT COUNT(*) FROM OrderDetails WHERE ProductID = ?";

    public final String ADD_ORDER_DETAILS
            = "INSERT INTO OrderDetails (OrderID, ProductID, UnitPrice, Quantity) VALUES (?, ?, ?, ?)";
    public final String FIND_ORDER_DETAILS_BY_ORDER_ID
            = "SELECT od.OrderID, od.ProductID, od.UnitPrice AS OrderUnitPrice, od.Quantity, "
            + "p.ProductName, p.QuantityPerUnit, p.UnitPrice AS ProductPrice, p.ProductImage, "
            + "p.Description, p.IsPizzaOfTheWeek, p.Status AS ProductStatus, "
            + "p.CreatedAt AS ProductCreatedAt, p.UpdatedAt AS ProductUpdatedAt, "
            + "c.CategoryID, c.CategoryName, c.Description AS CategoryDesc, c.Status AS CategoryStatus, "
            + "s.SupplierID, s.CompanyName, s.Address AS SupplierAddress, s.Phone, s.Status AS SupplierStatus, "
            + "o.OrderDate, o.RequiredDate, o.ShippedDate, o.Freight, o.ShipAddress, "
            + "o.Status AS OrderStatus, o.CreatedAt AS OrderCreatedAt, o.UpdatedAt AS OrderUpdatedAt, "
            + "a.AccountID, a.UserName, a.Password, a.FullName, a.Email, a.Phone AS AccountPhone, "
            + "a.Address AS AccountAddress, a.Type, a.Status AS AccountStatus, "
            + "a.CreatedAt AS AccountCreatedAt, a.UpdatedAt AS AccountUpdatedAt "
            + "FROM OrderDetails od "
            + "JOIN Products p ON od.ProductID = p.ProductID "
            + "JOIN Categories c ON p.CategoryID = c.CategoryID "
            + "JOIN Suppliers s ON p.SupplierID = s.SupplierID "
            + "JOIN Orders o ON od.OrderID = o.OrderID "
            + "JOIN Accounts a ON o.AccountID = a.AccountID "
            + "WHERE od.OrderID = ?";

    public static final String SEARCH_ORDER_WITH_DETAILS_BASE
            = "SELECT od.OrderID, od.ProductID, od.UnitPrice AS OrderUnitPrice, od.Quantity, "
            + "p.ProductName, p.QuantityPerUnit, p.UnitPrice AS ProductPrice, p.ProductImage, "
            + "p.Description, p.IsPizzaOfTheWeek, p.Status AS ProductStatus, "
            + "p.CreatedAt AS ProductCreatedAt, p.UpdatedAt AS ProductUpdatedAt, "
            + "c.CategoryID, c.CategoryName, c.Description AS CategoryDesc, c.Status AS CategoryStatus, "
            + "s.SupplierID, s.CompanyName, s.Address AS SupplierAddress, s.Phone, s.Status AS SupplierStatus, "
            + "o.OrderDate, o.RequiredDate, o.ShippedDate, o.Freight, o.ShipAddress, "
            + "o.Status AS OrderStatus, o.CreatedAt AS OrderCreatedAt, o.UpdatedAt AS OrderUpdatedAt, "
            + "a.AccountID, a.UserName, a.Password, a.FullName, a.Email, a.Phone AS AccountPhone, "
            + "a.Address AS AccountAddress, a.Type, a.Status AS AccountStatus, "
            + "a.CreatedAt AS AccountCreatedAt, a.UpdatedAt AS AccountUpdatedAt "
            + "FROM OrderDetails od "
            + "JOIN Products p ON od.ProductID = p.ProductID "
            + "JOIN Categories c ON p.CategoryID = c.CategoryID "
            + "JOIN Suppliers s ON p.SupplierID = s.SupplierID "
            + "JOIN Orders o ON od.OrderID = o.OrderID "
            + "JOIN Accounts a ON o.AccountID = a.AccountID "
            + "WHERE 1=1 ";

    /**
     * Query in table Order;
     */
    public final String ADD_ORDER
            = "INSERT INTO Orders (AccountID, OrderDate, RequiredDate, ShippedDate, Freight, ShipAddress, Status, CreatedAt, UpdatedAt) "
            + "OUTPUT INSERTED.OrderID VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    public final String FIND_ALL_ORDER
            = "SELECT "
            + "o.OrderID, o.AccountID, o.OrderDate, o.RequiredDate, o.ShippedDate, "
            + "o.Freight, o.ShipAddress, o.Status AS OrderStatus, o.CreatedAt AS OrderCreated, o.UpdatedAt AS OrderUpdated, "
            + "a.AccountID, a.UserName, a.FullName, a.Email, a.Phone, a.Address, "
            + "a.Type, a.Status AS AccountStatus, a.CreatedAt AS AccountCreated, a.UpdatedAt AS AccountUpdated "
            + "FROM Orders o "
            + "JOIN Accounts a ON o.AccountID = a.AccountID "
            + "ORDER BY o.OrderID DESC";

    public final String FIND_ORDERS_BY_ACCOUNT_ID
            = "SELECT "
            + "o.OrderID, o.AccountID, o.OrderDate, o.RequiredDate, o.ShippedDate, "
            + "o.Freight, o.ShipAddress, o.Status AS OrderStatus, o.CreatedAt AS OrderCreated, o.UpdatedAt AS OrderUpdated, "
            + "a.AccountID, a.UserName, a.FullName, a.Email, a.Phone, a.Address, "
            + "a.Type, a.Status AS AccountStatus, a.CreatedAt AS AccountCreated, a.UpdatedAt AS AccountUpdated "
            + "FROM Orders o "
            + "JOIN Accounts a ON o.AccountID = a.AccountID "
            + "WHERE o.AccountID = ? "
            + "ORDER BY o.OrderID DESC";

    public final String UPDATE_ORDER_BY_ID
            = "UPDATE Orders SET "
            + "Status = ?, "
            + "ShippedDate = ?, "
            + "Freight = ?, "
            + "ShipAddress = ?, "
            + "UpdatedAt = ? "
            + "WHERE OrderID = ?";

    public final String FIND_ORDER_BY_ID
            = "SELECT o.*, a.AccountID, a.UserName, a.Password, a.FullName, a.Email, a.Phone, "
            + "a.Address, a.Type, a.Status AS AccountStatus, a.CreatedAt AS AccCreatedAt, a.UpdatedAt AS AccUpdatedAt "
            + "FROM Orders o JOIN Accounts a ON o.AccountID = a.AccountID "
            + "WHERE o.OrderID = ?";

    /**
     * Query in table Categories;
     */
    public final String FIND_ALL_CATEGORY
            = "SELECT * FROM Categories";

    public final String FIND_BY_ID_CATEGORY
            = "SELECT * FROM Categories WHERE CategoryID = ?";

    public final String ADD_CATEGORY
            = "INSERT INTO Categories (CategoryName, Description, Status) VALUES (?, ?, ?)";

    public final String UPDATE_CATEGORY_BY_ID
            = "UPDATE Categories SET CategoryName=?, Description=?, Status=? WHERE CategoryID=?";

    public final String DELETE_CATEGORY_BY_ID
            = "UPDATE Categories SET status = false WHERE categoryId = ?";

    /**
     * Query in table Suppliers;
     */
    public final String FIND_ALL_Supplier
            = "SELECT * FROM Suppliers";

    public final String FIND_BY_ID_Supplier
            = "SELECT * FROM Suppliers WHERE SupplierID = ?";

    public final String ADD_Supplier
            = "INSERT INTO Suppliers (companyName, address, phone, status) VALUES (?, ?, ?, ?)";

    public final String UPDATE_Supplier_BY_ID
            = "UPDATE Suppliers SET companyName = ?, address = ?, phone = ?, status = ? WHERE supplierId = ?";
}
