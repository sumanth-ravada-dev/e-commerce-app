package com.stschool.ecommerce.controller;

import com.stschool.ecommerce.exception.ProductExistsException;
import com.stschool.ecommerce.exception.ProductNotFoundException;
import com.stschool.ecommerce.model.Product;
import com.stschool.ecommerce.service.ProductService;

public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    public Product save(Product product) throws ProductExistsException {
        return productService.save(product);
    }
    public Product getById(int id) throws ProductNotFoundException{
        return productService.getById(id);
    }
    public Product update(Product product) throws ProductNotFoundException{
        return productService.update(product);
    }
    public void deleteById(int id) throws ProductNotFoundException{
        productService.deleteById(id);
    }
    public void delete(Product product) throws ProductNotFoundException{
        productService.delete(product);
    }
}
