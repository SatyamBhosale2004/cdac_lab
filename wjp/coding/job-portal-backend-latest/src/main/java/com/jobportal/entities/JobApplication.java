package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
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
@Table(name = "job_applications",
uniqueConstraints = @UniqueConstraint(columnNames = {"job_id","candidate_id"})
)
@AttributeOverrides({@AttributeOverride(name = "createdOn", column = @Column(name = "application_date")),@AttributeOverride(name = "id", column = @Column(name = "application_id"))
})
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class JobApplication extends BaseEntity {

	@NonNull
	@Column(length = 1000, name = "cover_letter")
	private String coverLetter;

	
	@Enumerated(EnumType.STRING)	
	@Column(nullable = false)
	private ApplicationStatus status = ApplicationStatus.APPLIED;
	
	//Establish uni dir association JobApplication *----->1 Job
	@ManyToOne(optional = false)
	@JoinColumn(name="job_id",nullable = false)
	private Job appliedJob;
	
	//Establish uni dir association JobApplication *-----1 Candidate
	@ManyToOne(optional = false)
	@JoinColumn(name="candidate_id",nullable = false)
	private Candidate applicant;

	

}
