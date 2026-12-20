package com.cdac.entities;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "products")
@AttributeOverride(name = "id", column = @Column(name = "product_id"))
@NoArgsConstructor

@Getter
@Setter
@ToString(callSuper = true)
public class Product extends BaseEntity {
	
	@Column(nullable = false, length = 50)
	@NotBlank(message = "Name is required")
	private String name;

	
	@Column(nullable = false, length = 150)
	@NotBlank(message = "Description is required")
	private String description;

	
	@Column(nullable = false, name = "manufacture_date")
	@NotNull(message = "Enter manufacture date")
	@PastOrPresent(message = "Manufacture date cannot be in the future")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate manufactureDate;

//	@NonNull
//	@Column(nullable=false)
////	@NotBlank(message="Price is required")
/// 

	
	@Column(nullable = false)
	@NotNull(message = "Price is required")
	@Positive(message = "Price must be greater than 0")
	private Double price;

//	@NonNull
//	@Column(nullable=false,name="available_quantity")
////	@NotBlank(message="Enter quantity") 
	
	@Column(nullable = false, name = "available_quantity")
	@NotNull(message = "Enter quantity")
	@PositiveOrZero(message = "Quantity cannot be negative")
	private Integer availableQuantity;

//	@NonNull
//	@Enumerated(EnumType.STRING)
//	@Column(nullable=false,length=30)

	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
	@NotNull(message = "Please select a category")
	//maybe JsonProperty("frontend category")
	private Category category;

	
	@Column(nullable = false)
	private boolean status;// soft del
}
