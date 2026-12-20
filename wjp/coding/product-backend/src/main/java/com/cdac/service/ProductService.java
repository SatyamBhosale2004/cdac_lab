package com.cdac.service;

import java.util.List;

import com.cdac.entities.Product;

import jakarta.validation.Valid;

public interface ProductService {
	// method for listing all prod
	List<Product> getAllProducts();

	String addNewProduct(Product details);

	Product getProductDetailsById(Long productId);

	String updateProductDetails(Long productId, Product details);

	String deleteProductDetails(Long productId);

//	String deleteProductsDetailsById(Long product_id);
//	
//	String addProduct(@Valid Product details);
}
