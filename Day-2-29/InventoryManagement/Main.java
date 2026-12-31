package InventoryManagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
   
    public static void main(String[] args){

        

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Inventory Management System");
        System.out.println("AddProduct Click 1");
        System.out.println("DisplayProduct Click 2");
        System.out.println("UpdateProduct Click 3");
        System.out.println("DeleteProduct Click 4");

        System.out.println("Select the choice: ");

        int choice = sc.nextInt();
         InventoryOperations inventory = new InventoryOperations();

        switch(choice){
            case 1: 
               
                inventory.addProducts();
                 break;
            case 2:
                try {
                    inventory.displayProduct();
                } catch (CustomException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

                 default:
                    System.out.println("Invalid choice! Try again.");

        }
        

        
    }


       
}
    

    