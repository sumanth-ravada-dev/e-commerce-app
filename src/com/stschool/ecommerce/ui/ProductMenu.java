package com.stschool.ecommerce.ui;

import com.stschool.ecommerce.controller.ProductController;
import com.stschool.ecommerce.exception.ProductExistsException;
import com.stschool.ecommerce.factory.AppFactory;
import com.stschool.ecommerce.model.Product;

import java.io.IOException;

public class ProductMenu {

    public void addProductMenu() throws IOException {
        System.out.println("------------Add Main menu-------------");
        int id=InputUtil.getIntInput("Enter product id: ");
        String name=InputUtil.getStringInput("Enter product name: ");
        int maxRetailPrice=InputUtil.getIntInput("Enter max Retail Price");
        byte discountPercentage=InputUtil.getByteInput("Enter Discount ");
        boolean isAvailable=InputUtil.getBooleanInput("Enter availability ");
        String company=InputUtil.getStringInput("Enter Company: ");
        String category=InputUtil.getStringInput("Enter Category");

        Product product=new Product();
        product.setId(id)
                .setName(name)
                .setMaxRetailPrice(maxRetailPrice)
                .setDiscountPercentage(discountPercentage)
                .setAvailable(isAvailable)
                .setCompany(company)
                .setCategory(category);
        ProductController productController= AppFactory.getProductControllerInstance();
        try {
            Product savedProduct=productController.save(product);
            System.out.println("Product saved sucessfully !");
        }
        catch (ProductExistsException e){
            System.out.println("Product already exists !");
        }
    }
}
