package com.cdac.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.entities.Product;
import com.cdac.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {
	// dependency
	private final ProductService productService;

	/*
	 * descrip - all avaibla prod get uri - /product get method resp = list of prod
	 * -> json by jackson cuz @responsebody
	 */
	@GetMapping // here we wont render like thymeleaf
	public List<Product> getAvailableProducts() {
		return productService.getAllProducts();
	}

	/*
	 * descrip - add new prod uri - /product/add post method resp = lstring msg
	 */
	@PostMapping
	public String addNewProduct(@RequestBody Product details) {
		return productService.addNewProduct(details);
	}

	/*
	 * descrip - get user details by id
	 *  uri - /product/{poductid get method resp =
	 * product details
	 */
	@GetMapping("/{productId}")
	public Product getProductDetailsById(@PathVariable Long productId) {
		System.err.println("get prod id " + productId);
		try {
			return productService.getProductDetailsById(productId);
		} catch (Exception e) {
			System.out.println("Error " +e);
			return null;
		}
	}
	
	/*
	 * descrip - upadte user details by id
	 *  uri - /product/{poductid 
	 *  payload req body upadted user details
	 *  put method
	 *   resp = srtring msg
	 */
	@PutMapping("/{productId}")
	public String updateProductDetails(@RequestBody Product details,@PathVariable Long productId) {
		System.out.println("update product" +productId);
		return productService.updateProductDetails(productId,details);
	}
	/*
	 * descrip - del user details by id
	 *  uri - /product/{poductid 
	 *  del method
	 *   resp = srtring msg
	 */
	@DeleteMapping("{productId}")
	public String deleteProductDetailsById(@PathVariable Long productId) {
		System.out.println("delete prod" +productId);
		return productService.deleteProductDetails(productId);
	}
}
