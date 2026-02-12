package com.example.api_rest.repository;

import com.example.api_rest.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNomeContainingIgnoreCase(String nome);
}
