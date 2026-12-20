package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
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
//to add composite uniq constraint on job id and candidate id so dup applications doesnt exist
@Table(name="job_applications",uniqueConstraints = @UniqueConstraint(columnNames = {"candidate_id","job_id"}))
@AttributeOverride(name="id",column=@Column(name="application_id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(exclude= {"appliedJob","applicant"})
public class JobApplication extends BaseEntity{
	@NonNull
	@Column(name="cover_letter",length=1000)
	private String coverLetter;
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private ApplicationStatus status = ApplicationStatus.APPLIED;
	/*
	 * establish uni direc asso with
	 * jobapp *->* 1job
	 * 
	 */
	@ManyToOne
	@JoinColumn(name="job_id",nullable=false)
	private Job appliedJob;
	/*
	 * establish uni direc asso with
	 * jobapp *->1 candidate
	 * 
	 */
	@ManyToOne
	@JoinColumn(name="candidate_id",nullable=false)
	private Candidate applicant;
}
