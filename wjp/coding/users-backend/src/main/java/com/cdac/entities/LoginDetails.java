package com.cdac.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="login_details")
/*
 * optional
 * To replace the inherited column details by the sub  class specific details
 */
@AttributeOverride(name="id",column = @Column(name="user_id"))
@NoArgsConstructor //mandatory for persistence
/*
 * Lombok Creates a parameterized constructor with fields
 * - final
 * - non null fields
 */
@RequiredArgsConstructor
@Getter
@Setter
@ToString(exclude = "password")
public class LoginDetails extends BaseEntity {
	
	@NonNull //not null - lombok annotation
	@Column( nullable = false, length = 50)
	@NotBlank(message = "Full name is required!")
	private String fullName;//="abc";

	

	@NonNull
	@Column(nullable = false, unique = true, length = 100)
	@NotBlank(message = "Email is required!")
	private String email;//="abc@gmail.com";
	
	@NonNull
	@Column(nullable = false)
	@NotBlank(message = "Password is required!")
	private String password;
	
	@NonNull
	@Enumerated(EnumType.STRING)
	@JsonProperty("userRole")
	private Role role;
	
	private boolean status = true;//for soft delete operation
	
	
	private Integer regAmount;
	@Column(length = 20,unique = true)
	private String phone;
	
	private LocalDate dob;
	

}
