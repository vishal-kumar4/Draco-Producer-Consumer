package com.example.Draco.Repo;

import com.example.Draco.Model.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Products, Integer> {
    Page<Products> findByisDeletedFalse(Pageable pageable);
    // Repo to manage Products
}