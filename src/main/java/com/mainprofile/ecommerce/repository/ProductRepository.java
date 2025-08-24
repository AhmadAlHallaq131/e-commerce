package com.mainprofile.ecommerce.repository;


import com.mainprofile.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
