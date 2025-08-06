package com.infosys.spring_boot_crud_with_mysql.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infosys.spring_boot_crud_with_mysql.entity.Product;

@Repository
public interface ProductRepository  extends JpaRepository<Product, Integer>{

}
 