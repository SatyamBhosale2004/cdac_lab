package com.jobportal.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
//Lombok annotations
@Getter
@Setter
//JPA annotation
/*
 * Declares a non entity super class
 * - no table created
 * - These fields will be inherited by sub classes
 * - Can't add @Entity & @Table along with it
 */
@MappedSuperclass
public abstract class BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	//auto ID generation - default id generation strategy - AUTO . 
	private Long id;
	@CreationTimestamp
	@Column(name="created_on")
	private LocalDate createdOn;
	@UpdateTimestamp
	@Column(name="last_updated")
	private LocalDateTime lastUpdated;
}
