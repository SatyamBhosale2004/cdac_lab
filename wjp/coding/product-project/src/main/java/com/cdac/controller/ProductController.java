package com.cdac.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cdac.entities.Category;
import com.cdac.entities.Product;
import com.cdac.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

	private final ProductService productService;

	@GetMapping("/list")
	public String renderProductList(Model map) {
		map.addAttribute("products", productService.getAllProducts());
		return "/product/list";
	}
	
	@GetMapping("/delete/{product_id}")
	private String softDeleteProducts(@PathVariable Long product_id,Model map) {
		map.addAttribute("msg",productService.deleteProductsDetailsById(product_id));
		return "redirect:/product/list";	
	}
	
	@GetMapping("/add")
	private String renderAddProductForm(Model map) {
		map.addAttribute("product", new Product());
		map.addAttribute("categories", Category.values());
		return "product/add";
	}
	
	@PostMapping("/add")
	private String processAddProduct(@ModelAttribute("product")@Valid Product details,BindingResult bindingResult,Model map) {
		if(bindingResult.hasErrors()) {
			map.addAttribute("categories",Category.values());
			return "product/add";
		}
		productService.addProduct(details);
		return "redirect:/product/list";
	}
	
}
