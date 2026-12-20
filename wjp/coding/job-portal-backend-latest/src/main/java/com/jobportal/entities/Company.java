package com.jobportal.entities;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "companies")
//@AttributeOverride(name="id",column=@Column(name="company_id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString
public class Company extends BaseEntity{

    @NonNull
    @Column(nullable = false, unique = true, length = 100)
    private String companyName;

    @NonNull
    @Column(nullable = false, length = 50)
    private String location;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private Industry industry;
    
    private boolean status=true;//for soft delete
    
    /*
	 * Establish uni dir association
	 * Company(Recruiter) 1------>1 LoginDetails
	 * owning side - Company (containing FK column - user_id)
	 */
	@OneToOne(optional = false)
	//maps shared PK with LoginDetails & also add FK constraint
	@MapsId
	@JoinColumn(name="company_id",nullable = false)
	private LoginDetails details;
    
}