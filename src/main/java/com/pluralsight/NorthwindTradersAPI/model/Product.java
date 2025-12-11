package com.pluralsight.NorthwindTradersAPI.model;

public class Product {

    // CLASS ATTRIBUTES
    private Integer productId;
    private String productName;
    private Integer categoryId;
    private Double unitPrice;

    // CONSTRUCTORS
    // empty constructor
    public Product() {
    }

    // parameterized constructor
    public Product(Integer productId, String productName, Integer categoryId, Double unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.categoryId = categoryId;
        this.unitPrice = unitPrice;
    }



    // GETTER AND SETTERS
    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    // toString method...
    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", categoryId=" + categoryId +
                ", unitPrice=" + unitPrice +
                '}';
    }
}