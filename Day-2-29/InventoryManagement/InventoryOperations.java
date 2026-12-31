package InventoryManagement;

import java.util.ArrayList;
import java.util.Scanner;

public class InventoryOperations implements Inventory {

     static ArrayList<Product> products = new ArrayList<>();

     public void addProducts(){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Product ID: ");
            int productId = sc.nextInt();
            System.out.println("Enter Product Name: ");
            String productName = sc.next();
            System.out.println("Enter Price: ");
            double price = sc.nextDouble();
            System.out.println("Enter Quality: ");
            String quality = sc.next();

            Product product = new Product(productId, productName, price, quality);
            products.add(product);
            System.out.println("Product added successfully!");


        }


    public void displayProduct() throws CustomException{
        for(Product product : products){
            
        System.out.println("Product ID: " + product.getProductId());
        System.out.println("Product Name: " + product.getProductName());
        System.out.println("Price: " + product.getPrice());
        System.out.println("Quality: " + product.getQuality());
        }

        if(products.isEmpty()){
            throw new CustomException("No products available to display.");
        }
    }
    
}
