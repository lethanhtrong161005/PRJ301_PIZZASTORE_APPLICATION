package pizzastore.model;

import java.time.LocalDateTime;

public class Product {

    private int productId;
    private String productName;
    private Supplier supplier;
    private Category category;
    private String quantityPerUnit;
    private double unitPrice;
    private String productImage;
    private String description;
    private boolean isPizzaOfTheWeek;
    private boolean status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Product() {
    }
    
    

    public Product(int productId, String productName, Supplier supplier, Category category, String quantityPerUnit, double unitPrice, String productImage, String description, boolean isPizzaOfTheWeek, boolean status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.productId = productId;
        this.productName = productName;
        this.supplier = supplier;
        this.category = category;
        this.quantityPerUnit = quantityPerUnit;
        this.unitPrice = unitPrice;
        this.productImage = productImage;
        this.description = description;
        this.isPizzaOfTheWeek = isPizzaOfTheWeek;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getQuantityPerUnit() {
        return quantityPerUnit;
    }

    public void setQuantityPerUnit(String quantityPerUnit) {
        this.quantityPerUnit = quantityPerUnit;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getProductImage() {
        return productImage;
    }

    public void setProductImage(String productImage) {
        this.productImage = productImage;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isIsPizzaOfTheWeek() {
        return isPizzaOfTheWeek;
    }

    public void setIsPizzaOfTheWeek(boolean isPizzaOfTheWeek) {
        this.isPizzaOfTheWeek = isPizzaOfTheWeek;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
}
