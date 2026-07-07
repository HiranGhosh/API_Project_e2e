package com.hirantutorial.productservice.service;

import com.hirantutorial.productservice.model.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAllProducts();
    Product getProductById(long id);
    void deleteProductById(long id);
    Product updateProductById(long id, int quantity);
}
