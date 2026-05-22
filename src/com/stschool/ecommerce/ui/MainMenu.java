package com.stschool.ecommerce.ui;

import java.io.IOException;

public class MainMenu {
    public void start() throws IOException {
        System.out.println("--------Product Menu---------");
        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Sea Products");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("6. Exit");
        System.out.println("-----------------");

        int choice=InputUtil.getIntInput("Enter your Choice:");

        switch (choice){
            case 1 ->
            new ProductMenu().addProductMenu();
            case 6 -> System.exit(0);
            default -> System.out.println("Invalid choice ! ");
        }

    }
}
