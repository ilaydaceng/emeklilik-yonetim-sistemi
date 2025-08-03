package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {


	    private final ProductRepository repository;

	    public ProductService(ProductRepository repository) {
	        this.repository = repository;
	    }

	    public List<Product> getAll() {
	        return repository.findAll();
	    }

	    public Product getById(Long id) {
	        return repository.findById(id).orElse(null);
	    }

	    public Product save(Product product) {
	        return repository.save(product);
	    }

	    public void delete(Long id) {
	        repository.deleteById(id);
	    }

}
