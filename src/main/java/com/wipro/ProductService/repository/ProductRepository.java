package com.wipro.ProductService.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.ProductService.entity.Product;


public interface ProductRepository extends JpaRepository<Product, Integer> {

}