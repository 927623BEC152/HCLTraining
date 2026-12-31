package InventoryManagement;

public class Product {
    private int ProductId;
    private String ProductName;
    private double Price;
    private String Quality;

    
    //constractor
    public Product(int productId, String productName, double price, String quality) {
        ProductId = productId;
        ProductName = productName;
        Price = price;
        Quality = quality;
    }

    public int getProductId() {
        return ProductId;
    }

    public void setProductId(int productId) {
        ProductId = productId;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String productName) {
        ProductName = productName;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }

    public String getQuality() {
        return Quality;
    }

    public void setQuality(String quality) {
        Quality = quality;
    }

    
    

    


}
