package com.infosys.spring_boot_crud_with_mysql.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_crud_with_mysql.entity.Product;
import com.infosys.spring_boot_crud_with_mysql.mapper.ProductMapper;
import com.infosys.spring_boot_crud_with_mysql.request.ProductRequest;
import com.infosys.spring_boot_crud_with_mysql.response.ProductResponse;
import com.infosys.spring_boot_crud_with_mysql.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/product")
public class ProductController {

	@Autowired
	ProductService productService;
	
	@Autowired
	ProductMapper productMapper; 
	
	@RequestMapping(value = "/get",method = RequestMethod.GET)
	public String getData() {
		return "Noida QSPIDER";
	}
	
	
	@GetMapping(value = "/getAddition")
	public Integer getAdditionOfTwoNumber(
			@RequestParam("a") Integer a,
			@RequestParam("b") Integer b) {
		
		return a+b;
	}
	
	@PostMapping(value = "/saveProduct")
	public ResponseEntity<ProductResponse> saveProductController(@RequestBody @Valid ProductRequest productRequest) {
		
		Product product=productService.saveProductDao(productMapper.toProduct(productRequest));
		
		System.out.println(product);
		
		return ResponseEntity.ok(productMapper.toProductResponse(product));
	}
	
}
