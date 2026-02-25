package com.orderhub.monolith.repository;

import com.orderhub.monolith.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
