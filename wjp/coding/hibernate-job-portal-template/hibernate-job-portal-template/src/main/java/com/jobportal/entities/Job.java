package com.jobportal.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "jobs")
@AttributeOverride(name = "id", column = @Column(name = "job_id"))
@Getter
@Setter
@NoArgsConstructor
//generates a parameterized constructor using non null or final fields
@RequiredArgsConstructor 
@ToString(exclude= {"myCompany","skills"})

public class Job extends BaseEntity {

	@NonNull
	@Column(nullable = false, length = 100)
	private String title;

	@NonNull
	@Column(nullable = false, length = 1000)
	private String description;

	@NonNull
	@Column(nullable = false)
	private Integer salary;

	@NonNull
	@Column(nullable = false, length = 50)
	private String location;

	@NonNull
	@Column(name = "required_experience_years", nullable = false)
	private Integer requiredExperienceInYears;

	@NonNull
	@Enumerated(EnumType.STRING)
	@Column(name = "job_type", nullable = false)
	private JobType jobType;

	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private JobStatus status = JobStatus.AVAILABLE;
 
	/*
	 * Establish Job * ---> 1 Company uni directional association between the entities
	 */
	@ManyToOne
	@JoinColumn(name="company_id",nullable=false)
	private Company myCompany;
	
	/*
	 * many to many uni direc bet job and skills
	 * job *->* skill
	 * 
	 */
	@ManyToMany
	@JoinTable(name="my_job_skills",joinColumns = @JoinColumn(name="job_id"),inverseJoinColumns = @JoinColumn(name="skill_id"))
	private Set<Skill> skills = new HashSet<>();
	
}