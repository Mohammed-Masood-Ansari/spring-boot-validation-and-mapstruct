package com.infosys.spring_boot_crud_with_mysql.mapper;

import org.mapstruct.Mapper;

import com.infosys.spring_boot_crud_with_mysql.entity.Product;
import com.infosys.spring_boot_crud_with_mysql.request.ProductRequest;
import com.infosys.spring_boot_crud_with_mysql.response.ProductResponse;

@Mapper(componentModel = "spring")
public interface ProductMapper {

	//it will convert from ProductRequest to Product
	Product toProduct(ProductRequest productRequest);
	
	
	//it will convert from Product to ProductResponse
	ProductResponse toProductResponse(Product product);
}
