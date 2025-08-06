package com.infosys.spring_boot_crud_with_mysql.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.infosys.spring_boot_crud_with_mysql.entity.Product;
import com.infosys.spring_boot_crud_with_mysql.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	public Product saveProductDao(Product product) {

		return productRepository.saveAndFlush(product);

		//return product;
	}

}
