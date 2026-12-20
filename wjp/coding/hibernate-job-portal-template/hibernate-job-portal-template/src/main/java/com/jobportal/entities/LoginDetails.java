package com.jobportal.entities;

import java.time.LocalDate;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="login_details")
//to override inherited colu
@AttributeOverride(name="id",column=@Column(name="user_id"))
/*
 * Required const 
 * creates a param const
 * with final field and non null fields
 */
@RequiredArgsConstructor
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(exclude ="password")

public class LoginDetails extends BaseEntity {
	
	@NonNull
	@Column(name = "first_name", nullable = false, length = 50)
	private String firstName;
	
	@NonNull
	@Column(name="total_experience_in_years")
	private Integer totalExperienceInYears;
	
	@NonNull
	@Column(name="highest_qualification")
	private String highestQualification;
	
	@NonNull
	private LocalDate dob;
	
	@NonNull
	@Column( nullable = false, length = 50)
	private String lastName;

	@NonNull
	@Column(nullable = false, unique = true, length = 100)
	private String email;
	
	@NonNull
	@Column(nullable = false)
	private String password;
	
	@NonNull
	@Enumerated(EnumType.STRING)
	private UserRole role;
	
	private boolean status = true; // for soft delete 
}
