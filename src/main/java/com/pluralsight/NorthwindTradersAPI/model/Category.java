package com.pluralsight.NorthwindTradersAPI.model;

public class Category {

    // CLASS ATTRIBUTES
    private Integer categoryID;
    private String categoryName;

    // CONSTRUCTORS
    // empty constructor
    public Category() {
    }

    public Category(Integer categoryID, String categoryName) {
        this.categoryID = categoryID;
        this.categoryName = categoryName;
    }

    // GETTERS AND SETTERS
    public Integer getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(Integer categoryID) {
        this.categoryID = categoryID;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    // TO STRING...
    @Override
    public String toString() {
        return "Category{" +
                "categoryID=" + categoryID +
                ", categoryName='" + categoryName + '\'' +
                '}';
    }
}
