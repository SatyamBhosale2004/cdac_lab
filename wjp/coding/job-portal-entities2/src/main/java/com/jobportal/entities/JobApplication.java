package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
//to add composite unique constraint on job_id & candidate_id (so that duplicate applications can't be added)
@Table(name = "job_applications",
uniqueConstraints = @UniqueConstraint(columnNames = {"candidate_id","job_id"})
)
@AttributeOverride(name = "id", column = @Column(name = "application_id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor //non null & final
@ToString(exclude = {"appliedJob","applicant"})
public class JobApplication extends BaseEntity {

	@NonNull
	@Column(length = 1000, name = "cover_letter")
	private String coverLetter;

	
	@Enumerated(EnumType.STRING)	
	@Column(nullable = false)
	private ApplicationStatus status = ApplicationStatus.APPLIED;
	/*
	 * Establish uni dir association
	 * JobApplication *----->1 Job
	 */
	@ManyToOne
	@JoinColumn(name="job_id",nullable = false)//FK column name & NOT NULL constraint
	private Job appliedJob;
	
	/*
	 * Establish uni dir association
	 * JobApplication *----->1 Candidate
	 */
	@ManyToOne
	@JoinColumn(name="candidate_id",nullable = false)
	private Candidate applicant;
	
}
