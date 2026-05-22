package com.stschool.ecommerce.service;

import com.stschool.ecommerce.exception.ProductExistsException;
import com.stschool.ecommerce.exception.ProductNotFoundException;
import com.stschool.ecommerce.model.Product;
import com.stschool.ecommerce.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

public class ProductServiceImpl implements ProductService{

    private ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product save(Product product) throws ProductExistsException {
        //1. check if the product already exists(id)
        //2.if yes throw ProductExistsException
        //3.if no save the product
//        java.util.Optional<Product> byId =productRepository.findById(product.getId());
//        if(byId.isPresent())
//            throw new ProductExistsException("Product already exists");
//        return productRepository.save(product);
        productRepository.findById(product.getId()).ifPresent(p->{ throw new ProductExistsException("Product already exists" +product.getId());});

        return productRepository.save(product);
    }

    @Override
    public Product getById(int id) throws ProductNotFoundException {
        return productRepository.findById(id).orElseThrow(()->new ProductNotFoundException("Product not found with id "+id));

    }

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public Product update(Product product) throws ProductNotFoundException {
        productRepository.findById(product.getId()).orElseThrow(()->new ProductNotFoundException("Product not found with id "+product.getId()));
        return productRepository.update(product);
    }

    @Override
    public void deleteById(int id) throws ProductNotFoundException {

        productRepository.findById(id).orElseThrow(()->new ProductNotFoundException("Product not found with id "+id));

    }

    @Override
    public void delete(Product product) {
        getById(product.getId());
        productRepository.delete(product);
    }
}
