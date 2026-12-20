package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//lombok annotations
@NoArgsConstructor
@Getter
@Setter
@ToString
//JPA
@Entity
@Table(name="candidates")
@AttributeOverride(name="id",column = @Column(name="candidate_id"))
public class Candidate extends BaseEntity {
	@Column(name="highest_qualifications",length = 25)
	private String highestQualifications;
	@Column(length = 20,unique = true)
	private String phone;
	private Boolean status=true;
	@Column(name="total_experience_in_years")
	private Integer totalExperienceInYears;
	/*
	 * Candidate 1--->1 LoginDetails
	 * Association - HAS-A relationship 
	 */
	@OneToOne(optional = false) //mandatory association
	@JoinColumn(name="user_id",nullable = false)//not null
	private LoginDetails details;
	

}
