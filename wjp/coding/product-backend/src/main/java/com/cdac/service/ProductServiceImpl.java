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
	public String addNewProduct(Product details) {
		// TODO Auto-generated method stub
		//add validations
		Product savedProduct = productRepository.save(details);
		return "Successfully added product of id "+savedProduct.getId();
	}

	@Override
	public Product getProductDetailsById(Long productId) {
		// TODO Auto-generated method stub
		Product details = productRepository.findById(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Invalid user id"));
		return details;
	}

	@Override
	@Transactional
	public String updateProductDetails(Long productId, Product details) {
		// TODO Auto-generated method stub
		Product exisitngDetails = getProductDetailsById(productId);
		// now succ - detials found so persistent state
		//editable fields - name description price quantity
		exisitngDetails.setName(details.getName());
		exisitngDetails.setDescription(details.getDescription());
		exisitngDetails.setPrice(details.getPrice());
		exisitngDetails.setAvailableQuantity(details.getAvailableQuantity());
		
		return "Updated details";
	}

	@Override
	@Transactional
	public String deleteProductDetails(Long productId) {
		// TODO Auto-generated method stub
		if(productRepository.existsById(productId)) {
			productRepository.deleteById(productId);
			return "Product is deleted";
		}
		return "Invalid prod id sp prod not deleted";
	}	
}