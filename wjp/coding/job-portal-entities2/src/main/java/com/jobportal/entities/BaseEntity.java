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
import lombok.ToString;
@MappedSuperclass
@Getter
@Setter
@ToString
public class BaseEntity {
	@Id // PK
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long id;
	@CreationTimestamp
	@Column(name = "created_on")
	private LocalDate createdOn;
	@Column(name = "last_updated")
	@UpdateTimestamp
	private LocalDateTime lastUpdated;

}
