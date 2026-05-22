package com.stschool.ecommerce.repository;

import com.stschool.ecommerce.model.Product;
import com.stschool.ecommerce.util.CsvReader;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    private List<Product> products;
    public CsvReader csvReader;

    public ProductRepository(CsvReader csvReader) throws IOException {
        this.csvReader=csvReader;
        this.products=csvReader.getProductsFromCsv();
    }
    //CRUD Operations
    public Product save(Product product){
        this.products.add(product);
        return product;
    }
    public List<Product> findAll(){
        return this.products;
    }

    public Optional<Product> findById(int id){
        return this.products.stream().filter(p -> p.getId() == id).findFirst();
    }
    public Product update(Product product){

        /*1. replace the new elements with the old element based on index
        java.util.Optional<Product> productById= findById(product.getId());
        int index=products.indexOf(productById.get());
        products.set(index,product);

        2.remove the old element and add the new element
        products.remove(productById.get());
        products.add(product);

         */

        this.findById(product.getId()).ifPresent(p->p.setName(product.getName())
                .setAvailable(product.getIsAvailable())
                .setCategory(product.getCategory())
                .setCompany(product.getCompany())
                .setDiscountPercentage(product.getDiscountPercentage())
                .setManufacturedYear(product.getManufacturedYear())
                .setMaxRetailPrice(product.getMaxRetailPrice()));
        return product;
    }

    public void deleteById(int id){
        this.products.removeIf(p->p.getId()==id);
    }

    public void delete(Product product){
        this.products.remove(product);
    }
}
