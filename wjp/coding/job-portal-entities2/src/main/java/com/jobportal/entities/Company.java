package com.jobportal.entities;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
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
@AttributeOverride(name="id",column=@Column(name="company_id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(exclude = {"myDetails","jobs"})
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
     * Company 1---->1 LoginDetails
     */
    @OneToOne(optional = false,cascade = CascadeType.ALL)
    @JoinColumn(name="user_id",nullable = false)
    private LoginDetails myDetails;
    /*
     * Company 1---->* Job
     */
    @OneToMany(mappedBy = "myCompany",cascade = CascadeType.ALL)
    private List<Job> jobs=new ArrayList<>();
    
   
    
}