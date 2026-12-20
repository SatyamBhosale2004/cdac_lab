package com.cdac.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor //def const
//@AllArgsConstructor //param const 
@Getter
@Setter
@ToString(exclude = "password")
//jpa annotations
@Entity //mandate annotation to declare entity calss for this class hibernate will make table
@Table(name="users") //customize table name
public class User {
	public User(String fullName, String email, String password, LocalDate dob, String phone, UserRole role,
			Integer regAmount) {
		super();
		this.fullName = fullName;
		this.email = email;
		this.password = password;
		this.dob = dob;
		this.phone = phone;
		this.role = role;
		this.regAmount = regAmount;
	}
	@Id//for automatic id gen @GeneratedValue uses default id gen strat for mysql another table with name sequence or hibernate seq and uses id from it so for mysql use @GenratedValue(strategy=GenerationType.IDENTITY)
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name="user_id")
	private Long userId;
	@CreationTimestamp///auto gen date or time or datetime specify when record was inserted
	@Column(name="created_on")
	private LocalDate createdOn;
	@UpdateTimestamp//when record was updated
	@Column(name="last_updated")
	private LocalDateTime lastUpdated;
	@Column(name="full_name",nullable=false,length=100)
	private String fullName;
	@Column(length=100,unique=true,nullable=false)
	private String email;
	@Column(length=300,nullable=false)
	private String password;
	private LocalDate dob;
	@Column(length=20,unique=true,nullable=false)
	private String phone;
	@Enumerated(EnumType.STRING)
	private UserRole role;
	@Column(name="reg_amount",nullable=false)
	private Integer regAmount;
	
}
