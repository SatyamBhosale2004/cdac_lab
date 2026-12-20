package com.jobportal.entities;

import java.time.LocalDate;

import org.hibernate.annotations.RowId;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//lombok annotations
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = "myDetails")
//JPA
@Entity
@Table(name = "candidate")
@AttributeOverride(name = "id", column = @Column(name = "candidate_id"))
public class Candidate extends BaseEntity {
	@Column(name = "highest_qualififactions", length = 25)
	private String highestQualififactions;
	@Column(length = 20, unique = true)
	private String phone;
	private LocalDate dob;
	@Column(name = "linkedin_url", length = 150)
	private String linkedinUrl;
	@Column(length = 150)
	private String address;
	private Boolean status = true;
	@Column(name = "total_experience_in_years")
	private Integer totalExperienceInYears;
	/*
	 * candidate 1->1 login deatils has-a association - has a
	 * 
	 */
	@OneToOne(optional = false, cascade = CascadeType.ALL) // all - persist(save) merge(update) remove(delete)
															// detahced(remove l1 still in db) referesh(load latest
															// state from db -> l1(select)
	@JoinColumn(name = "user_id", nullable = false)
	private LoginDetails myDetails;

}
