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

@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {
	@Id // PK
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column
	private Long id;
	@CreationTimestamp

	private LocalDate createdOn;

	@UpdateTimestamp
	private LocalDateTime lastUpdated;

}
