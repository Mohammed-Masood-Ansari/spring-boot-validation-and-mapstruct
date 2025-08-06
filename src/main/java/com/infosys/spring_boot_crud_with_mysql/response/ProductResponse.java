package com.infosys.spring_boot_crud_with_mysql.response;

import java.time.LocalDate;

public record ProductResponse(

		Integer id,
		String name,
		String color,
		Double price,
		LocalDate mfd,
		LocalDate expd	
		
) {}
