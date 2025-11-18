package com.example.Draco.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Draco.Model.Products;
import com.example.Draco.Service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<Products> addProduct(@RequestBody Products product) {
        return productService.addProduct(product);
    }

    @PostMapping("/all")
    public ResponseEntity<List<Products>> addProducts(@RequestBody List<Products> products) {
        return ResponseEntity.ok(productService.addProducts(products));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        return productService.deleteProduct(id);
    }

    @PatchMapping
    public ResponseEntity<Products> updateProduct(@RequestBody Products product) {
        return productService.updateProduct(product);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Products> getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }

    @GetMapping
    public ResponseEntity<Page<Products>> getProducts(@RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(productService.getProducts(page, limit));
    }
}
