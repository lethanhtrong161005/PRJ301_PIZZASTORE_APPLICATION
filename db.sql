


CREATE DATABASE PizzaStore;
GO

USE PizzaStore;
GO

-- ===== Accounts =====
CREATE TABLE Accounts (
    AccountID INT IDENTITY PRIMARY KEY,
    UserName VARCHAR(50) UNIQUE NOT NULL,
    Password VARCHAR(100) NOT NULL,
    FullName NVARCHAR(100),
    Email VARCHAR(100),
    Phone VARCHAR(20),
    Address NVARCHAR(255),
    Type INT NOT NULL, -- 1 = Admin, 2 = Customer, 3 = Guest
    Status BIT DEFAULT 1,
    CreatedAt DATETIME DEFAULT GETDATE(),
    UpdatedAt DATETIME DEFAULT GETDATE()
);

INSERT INTO Accounts (UserName, Password, FullName, Email, Phone, Address, Type)
VALUES 
('admin', 'admin123', N'Admin Nguyen', 'admin@example.com', '0909123456', N'123 Le Loi, District 1', 1),
('john', '123', N'John Smith', 'john@example.com', '0911123456', N'456 Nguyen Hue, District 3', 2),
('guest01', '123', N'Guest User', 'guest1@demo.com', '0000000000', N'---', 3);
GO

-- ===== Categories =====
CREATE TABLE Categories (
    CategoryID INT IDENTITY PRIMARY KEY,
    CategoryName NVARCHAR(100) NOT NULL,
    Description NVARCHAR(255),
    Status BIT DEFAULT 1
);
GO

INSERT INTO Categories (CategoryName, Description)
VALUES 
(N'Standard', N'Common pizzas'),
(N'Specialities', N'Special pizzas');
GO

-- ===== Suppliers =====
CREATE TABLE Suppliers (
    SupplierID INT IDENTITY PRIMARY KEY,
    CompanyName NVARCHAR(100) NOT NULL,
    Address NVARCHAR(255),
    Phone VARCHAR(20),
    Status BIT DEFAULT 1
);
GO

INSERT INTO Suppliers (CompanyName, Address, Phone)
VALUES 
(N'Pizza Co', N'123 Pizza Street', '0909000001');
GO

-- ===== Products =====
CREATE TABLE Products (
    ProductID INT IDENTITY PRIMARY KEY,
    ProductName NVARCHAR(100) NOT NULL,
    SupplierID INT NOT NULL,
    CategoryID INT NOT NULL,
    QuantityPerUnit VARCHAR(50),
    UnitPrice DECIMAL(10, 2) CHECK (UnitPrice >= 0),
    ProductImage NVARCHAR(255),
    Description NVARCHAR(255),
    IsPizzaOfTheWeek BIT DEFAULT 0,
    Status BIT DEFAULT 1,
    CreatedAt DATETIME DEFAULT GETDATE(),
    UpdatedAt DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (SupplierID) REFERENCES Suppliers(SupplierID),
    FOREIGN KEY (CategoryID) REFERENCES Categories(CategoryID)
);
GO

INSERT INTO Products (ProductName, SupplierID, CategoryID, QuantityPerUnit, UnitPrice, ProductImage, Description, IsPizzaOfTheWeek)
VALUES 
(N'Capricciosa', 1, 1, '1 piece', 75000, 'Pizza_capricciosa.jpg', N'A classic pizza with a forest-inspired flavor.', 0),
(N'Hawaii', 1, 1, '1 piece', 88000, 'Hawaiian_pizza.jpg', N'A delicious tropical Hawaiian-style pizza.', 1),
(N'Margarita', 1, 1, '1 piece', 69000, 'Eq_it-na_pizza-margherita_sep2005_sml.jpg', N'A simple and classic pizza for everyone.', 0),
(N'Pescatore', 1, 1, '1 piece', 97000, 'dsc_0231.jpg', N'A seafood pizza with flavors from the ocean.', 1),
(N'Barcelona', 1, 2, '1 piece', 81000, 'pizza-jamon-dulce-y-champinone.jpg', N'A pizza inspired by the taste of Barcelona, Spain.', 0),
(N'Pepperoni', 1, 1, '1 piece', 92000, 'Pepperoni_pizza.jpg', N'Pizza topped with spicy pepperoni slices.', 0),
(N'Vegetarian Delight', 1, 1, '1 piece', 87000, 'Mexican_pizza.jpg', N'Pizza with fresh vegetables for vegetarians.', 0),
(N'Meat Lovers', 1, 1, '1 piece', 115000, 'Meat_lover_pizza.jpg', N'Pizza packed with multiple kinds of meat.', 1),
(N'Four Cheese', 1, 2, '1 piece', 98000, 'Pizza_quattro_formaggi.jpg', N'Special pizza with four types of rich cheese.', 0),
(N'Seafood Deluxe', 1, 2, '1 piece', 120000, 'Seafood_pizza.jpg', N'Deluxe seafood pizza with shrimp, squid, and clams.', 1),
(N'BBQ Chicken', 1, 2, '1 piece', 89000, 'BBQ_Chicken_Pizza.jpg', N'BBQ sauce chicken pizza perfect for any occasion.', 0);
GO

-- ===== Orders =====
CREATE TABLE Orders (
    OrderID INT IDENTITY PRIMARY KEY,
    AccountID INT NOT NULL,
    OrderDate DATETIME DEFAULT GETDATE(),
    RequiredDate DATETIME,
    ShippedDate DATETIME,
    Freight DECIMAL(10, 2) CHECK (Freight >= 0),
    ShipAddress NVARCHAR(255),
    Status VARCHAR(20) NOT NULL DEFAULT 'Pending',
    CreatedAt DATETIME DEFAULT GETDATE(),
    UpdatedAt DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (AccountID) REFERENCES Accounts(AccountID),
    CONSTRAINT chk_OrderStatus CHECK (Status IN ('Pending', 'Confirmed', 'Shipped', 'Delivered', 'Cancelled', 'Failed'))
);
GO

INSERT INTO Orders (AccountID, OrderDate, RequiredDate, ShippedDate, Freight, ShipAddress, Status)
VALUES 
(2, '2025-06-01', '2025-06-03', '2025-06-02', 15000, N'456 Nguyen Hue, District 3', 'Shipped'),
(2, '2025-06-05', '2025-06-07', '2025-06-06', 20000, N'456 Nguyen Hue, District 3', 'Shipped'),
(2, '2025-06-10', '2025-06-12', NULL, 18000, N'456 Nguyen Hue, District 3', 'Pending'),
(3, '2025-06-15', '2025-06-17', NULL, 12000, N'---', 'Pending');
GO

-- ===== OrderDetails =====
CREATE TABLE OrderDetails (
    OrderID INT NOT NULL,
    ProductID INT NOT NULL,
    UnitPrice DECIMAL(10, 2) CHECK (UnitPrice >= 0),
    Quantity INT CHECK (Quantity > 0),
    PRIMARY KEY (OrderID, ProductID),
    FOREIGN KEY (OrderID) REFERENCES Orders(OrderID),
    FOREIGN KEY (ProductID) REFERENCES Products(ProductID) ON DELETE CASCADE
);
GO

-- Khớp giá lại cho đúng với bảng Products mới
INSERT INTO OrderDetails (OrderID, ProductID, UnitPrice, Quantity)
VALUES 
-- Order 1
(1, 1, 75000, 2), -- Capricciosa
(1, 2, 88000, 1),

-- Order 2
(2, 3, 69000, 3), -- Margarita
(2, 6, 92000, 2), -- Pepperoni

-- Order 3
(3, 8, 115000, 1), -- Meat Lovers
(3, 10, 120000, 1), -- Seafood Deluxe

-- Order 4
(4, 4, 97000, 2); -- Pescatore
GO

-- ===== Indexes for Optimization =====
CREATE INDEX idx_product_name ON Products(ProductName);
CREATE INDEX idx_order_date ON Orders(OrderDate);
CREATE INDEX idx_account_type ON Accounts(Type);
GO

CREATE PROCEDURE sp_SalesByProduct
    @StartDate DATE,
    @EndDate DATE
AS
BEGIN
    SELECT 
        P.ProductID,
        P.ProductName,
        SUM(OD.Quantity) AS TotalQuantity,
        SUM(OD.Quantity * OD.UnitPrice) AS TotalRevenue
    FROM Orders O
    JOIN OrderDetails OD ON O.OrderID = OD.OrderID
    JOIN Products P ON OD.ProductID = P.ProductID
    WHERE O.OrderDate BETWEEN @StartDate AND @EndDate
      AND O.Status IN ('Confirmed', 'Shipped', 'Delivered')
    GROUP BY P.ProductID, P.ProductName
    ORDER BY TotalRevenue DESC;
END;

EXEC sp_SalesByProduct @StartDate = '2025-06-01', @EndDate = '2025-07-31';



