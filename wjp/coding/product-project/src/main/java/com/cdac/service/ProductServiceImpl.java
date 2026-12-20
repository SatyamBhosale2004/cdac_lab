package com.cdac.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.custom.exceptions.ResourceNotFoundException;
import com.cdac.entities.Category;
import com.cdac.entities.Product;
import com.cdac.repository.ProductRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;
	
	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findByStatusTrue();
	}
	
	@Override
	@Transactional
	public String deleteProductsDetailsById(Long product_id) {
		//find prod by id
		Product productDetails = productRepository.findById(product_id)
				.orElseThrow(()-> new ResourceNotFoundException("Invalid product id"));
		//set status as false for soft delete
		productDetails.setStatus(false);
		return "Soft deleted products";
	}

	@Override
	@Transactional
	public String addProduct(@Valid Product details) {
		// TODO Auto-generated method stub
		if(productRepository.existsByName(details.getName()))
				throw new RuntimeException("Same product with same name already exisits");
		//if uniq name set status true for new prod
		details.setStatus(true);
		//save to sql
		Product savedProducts = productRepository.save(details);
		
		return "Product added successfully";
	}
	
	
}
