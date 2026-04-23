package com.export.agroexport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.export.agroexport.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
