package com.cdac.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entities.Product;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long>{
	//list products with
	List<Product> findByStatusTrue();
	
//	boolean existsByName(String name); 
}
