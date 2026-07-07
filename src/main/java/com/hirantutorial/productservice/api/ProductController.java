package com.hirantutorial.productservice.api;

import com.hirantutorial.productservice.model.Product;
import com.hirantutorial.productservice.service.ProductService;
import com.hirantutorial.productservice.service.ProductServiceImplementation;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable("id") long id) {
        return productService.getProductById(id);
    }

    @PostMapping
     public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @DeleteMapping("/{id}")
     public void deleteProductById(@PathVariable("id") long id) {
        productService.deleteProductById(id);
    }

    @PatchMapping("/{id}/{quantity}")
     public Product updateProductById(@PathVariable("id") long id, @PathVariable("quantity") int quantity) {
        return productService.updateProductById(id, quantity);
    }
}
