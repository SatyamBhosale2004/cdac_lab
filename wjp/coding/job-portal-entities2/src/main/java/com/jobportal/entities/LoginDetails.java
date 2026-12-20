package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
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
	@Column(name = "first_name", nullable = false, length = 50)
	private String firstName;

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
	private Role role;
	
	private boolean status = true;//for soft delete operation

}
