package com.infosys.spring_boot_crud_with_mysql.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

public record ProductRequest(
	
	@NotBlank(message = "Name Must Not be blank")
	String name,
	@NotBlank(message = "Color must not be blank")
	String color,
	@NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
	Double price,
	@NotNull(message = "Manufacturing date is required")
	@PastOrPresent(message = "Manufacturing date must be in the past or present")
	LocalDate mfd,
	@NotNull(message = "Manufacturing date is required")
	@Future(message = "Expiry date must be in the future")
	LocalDate expd	
) {}
