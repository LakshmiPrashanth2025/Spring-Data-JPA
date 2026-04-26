package com.example.spring.data.jpaworkshop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring.data.jpaworkshop.entity.Product;
import com.example.spring.data.jpaworkshop.projection.ProductView;
import com.example.spring.data.jpaworkshop.services.ProductService;

@RestController
public class ProductController {
	
	private final ProductService productService;
	
	public ProductController(ProductService service) {
		this.productService = service;
	}

	@GetMapping("/products")
	public List<Product> getAllProducts() {
		return productService.getAllProducts();
	}
	
	@GetMapping("/products/page/{page}/size/{size}")
	public List<Product> getProducts(@PathVariable int page, @PathVariable int size) {
		return productService.getProducts(page, size);
	}
	
	@GetMapping("/products/name/{name}")
	public List<ProductView> getProductsByName(@PathVariable String name) {
		return productService.getProductByName(name);
	}
	
	
	@PostMapping("/products")
	public String addProduct(@RequestBody Product product) {
		return productService.addProduct(product);
	}
	
	@DeleteMapping("/products/{id}")
	public String deleteProduct(@PathVariable int id) {
		return productService.deleteProduct(id);
	}
	
	@PutMapping("/products/{id}")
	public String updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
		return productService.updateProduct(id, updatedProduct);
	}
}
