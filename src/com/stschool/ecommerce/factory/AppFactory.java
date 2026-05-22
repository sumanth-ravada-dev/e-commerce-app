package com.stschool.ecommerce.factory;

import com.stschool.ecommerce.controller.ProductController;
import com.stschool.ecommerce.repository.ProductRepository;
import com.stschool.ecommerce.service.ProductService;
import com.stschool.ecommerce.service.ProductServiceImpl;
import com.stschool.ecommerce.util.CsvReader;

import java.io.IOException;

public class AppFactory {

    private static CsvReader csvReader=null;
    private static ProductRepository productRepository=null;
    private static ProductService productService=null;
    private static ProductController productController=null;

    //singleton instance
    public static CsvReader getCsvReader(){
        if (csvReader==null){
            csvReader=new CsvReader();
        }
        return csvReader;
    }

    public static ProductRepository getRepositoryInstance() throws IOException {
        if (productRepository==null){
            productRepository=new ProductRepository(getCsvReader());
        }
        return productRepository;
    }
    public static ProductService getProductServiceInstance() throws IOException {
        if (productService==null){
            productService=new ProductServiceImpl(getRepositoryInstance());
        }
        return productService;
    }

    public static ProductController getProductControllerInstance() throws IOException {
        if (productController==null){
            productController=new ProductController(getProductServiceInstance());
        }
        return productController;
    }
}
