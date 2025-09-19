package com.shubham.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shubham.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

}
