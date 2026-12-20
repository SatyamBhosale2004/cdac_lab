package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="login_details")
//to override the inherited column - to change the column name
@AttributeOverride(name="id",column = @Column(name="user_id"))

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class LoginDetails extends BaseEntity {
	
	
	@Column(name = "first_name", nullable = false, length = 50)
	private String firstName;

	
	@Column( nullable = false, length = 50)
	private String lastName;


	@Column(nullable = false, unique = true, length = 100)
	private String email;
	
	
	@Column(nullable = false)
	private String password;
	
	
	@Enumerated(EnumType.STRING)
	private UserRole role;

}
