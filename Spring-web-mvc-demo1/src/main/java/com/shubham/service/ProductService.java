package com.shubham.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.shubham.entity.Product;
import com.shubham.repo.ProductRepository;

@Service
public class ProductService {
	
	
	private ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}
	
	public boolean saveProduct(Product product)
	{
		productRepository.save(product);
		return true;
		
	}
	public List<Product> getProducts()
	{
		List<Product> all = productRepository.findAll();
		return all;
	
	}

}
