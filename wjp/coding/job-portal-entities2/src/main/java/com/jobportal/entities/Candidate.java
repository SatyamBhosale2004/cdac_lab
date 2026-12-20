package com.jobportal.entities;

import java.time.LocalDate;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//JPA annotations
@Entity
@Table(name = "candidates")
@AttributeOverride(name="id",column = @Column(name="candidate_id"))
//lombok annotations
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(exclude = "myDetails")
public class Candidate extends BaseEntity {
	

	@NonNull
	@Column(length = 15, unique = true)
	private String phone;

	@NonNull
	@Column(name="total_experience_in_years")
	private Integer totalExperienceInYears;

	@NonNull
	@Column(name="highest_qualification")
	private String highestQualification;

	
	@NonNull
	private LocalDate dob;
	
	@NonNull
    @Column(length = 500)
    private String address;
	
	@NonNull
    @Column(name="linkedin_url")
    private String linkedinUrl;
    
    private boolean status = true;
    /*
     * Establish uni dir association
     * Candidate 1--->1 LoginDetails
     * @OneToOne - mandatory annotation (otherwise Exception)
     * optional =false => login details MUST exist for every candidate  
     * 
     */
    @OneToOne(optional =false,cascade = CascadeType.ALL) 
    @JoinColumn(name="user_id",nullable = false)
    private LoginDetails myDetails;
     
	
}
