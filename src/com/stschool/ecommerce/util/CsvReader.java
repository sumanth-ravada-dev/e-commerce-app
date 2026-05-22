package com.stschool.ecommerce.util;

import com.stschool.ecommerce.model.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public List<Product> getProductsFromCsv() throws IOException {

        File file=new File("C://Users//HP//Downloads//products.csv");
        BufferedReader br=new BufferedReader(new FileReader(file));
        br.readLine();
        String productData=br.readLine();
        List<Product> products=new ArrayList<>();
        while(productData!=null){
            String[] data=productData.split(",");
            Product product=new Product();
            product.setId(Integer.parseInt(data[0]))
                   .setName(data[1])
                   .setMaxRetailPrice(Integer.parseInt(data[2]))
                   .setDiscountPercentage(Byte.parseByte(data[3]))
                   .setAvailable(Boolean.parseBoolean(data[4]))
                   .setCompany(data[5])
                   .setCategory(data[6])
                   .setManufacturedYear(Integer.parseInt(data[7]));
            products.add(product);
            productData=br.readLine();

        }
        return products;
    }
}
