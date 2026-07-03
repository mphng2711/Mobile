package models;

import java.io.Serializable;

public class Product implements Serializable {
    private String productID;
    private String productName;
    private double unitPrice;
    private String imageLink;
    private String categoryID;

    public Product() {}

    public Product(String productID, String productName, double unitPrice, String imageLink, String categoryID) {
        this.productID = productID;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.imageLink = imageLink;
        this.categoryID = categoryID;
    }

    public String getProductID() { return productID; }
    public void setProductID(String productID) { this.productID = productID; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public String getImageLink() { return imageLink; }
    public void setImageLink(String imageLink) { this.imageLink = imageLink; }

    public String getCategoryID() { return categoryID; }
    public void setCategoryID(String categoryID) { this.categoryID = categoryID; }

    @Override
    public String toString() {
        return productName + " - " + unitPrice;
    }
}
