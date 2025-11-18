package com.example.Draco.Service;

import java.util.List;

import com.example.Draco.Events.*;
import com.example.Draco.Events.Topics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.Draco.Model.Products;
import com.example.Draco.Repo.ProductRepo;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;


    public ResponseEntity<Products> addProduct(Products product) {
        Products saved = repo.save(product);

        // publish event to kafka
        kafkaTemplate.send(
                Topics.PRODUCT_CREATED,
                new ProductCreatedEvent(saved)
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Add multiple products
    public List<Products> addProducts(List<Products> products) {
        List<Products> saved = repo.saveAll(products);
        for (Products p : saved) {
            kafkaTemplate.send(Topics.PRODUCT_CREATED, new ProductCreatedEvent(p));
        }
        return saved;
    }

    // ------------------------
    // DELETE PRODUCT + EVENT
    // ------------------------
    public ResponseEntity<String> deleteProduct(int id) {
        return repo.findById(id).map(existing -> {
            existing.setDeleted(true);
            repo.save(existing);

            // publish event
            kafkaTemplate.send(Topics.PRODUCT_DELETED, new ProductDeletedEvent(id));

            return ResponseEntity.ok("Product deleted successfully: " + id);
        }).orElse(ResponseEntity.notFound().build());
    }
    // ------------------------
    // UPDATE PRODUCT + EVENT
    // ------------------------
    public ResponseEntity<Products> updateProduct(Products product) {
        return repo.findById(product.getId()).map(existing -> {
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setType(product.getType());
            existing.setQuantity(product.getQuantity());

            Products updated = repo.save(existing);

            // 🔥 send update event
            kafkaTemplate.send(
                    Topics.PRODUCT_UPDATED,
                    new ProductUpdatedEvent(updated)
            );

            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }


    public ResponseEntity<Products> getProductById(int id) {
        return repo.findById(id)
                .filter(products -> !products.isDeleted())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public Page<Products> getProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return repo.findByisDeletedFalse(pageable);
    }
}
