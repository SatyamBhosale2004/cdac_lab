	package com.jobportal.entities;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude="myDetails")
public class Company extends BaseEntity{

    
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 50)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private Industry industry;
    
    private boolean status=true;//for soft delete
    /*
     * cmpany 1->1 login details 
     */
    @OneToOne(optional = false,cascade = CascadeType.ALL,fetch = FetchType.LAZY)//made lazy cuz was getting login logindetails as well when tested the bidirec via join in jpql cuz this is eager
    @JoinColumn(name="user_id",nullable=false) 
    private LoginDetails myDetails;
    
    /*
     * Company 1->*job
     * not recom making def as eager as if had 10000 jobs then all details will be fetched at statup
     */
    @OneToMany(mappedBy="myCompany",cascade= CascadeType.ALL)
    private List<Job> jobs = new ArrayList<>();
    
    /*
     * make above bi direc then
     * 1->m list m-m set
     * @ObetoMany
     * private List<Job> jobs = new ArrayList<>(); then exlude in tustring the jobs
     * for hibernate to know which is many which one automatically then
     * use mappedby so extra table when join that compaines_job not needed so mapped by is applied on inverse side of owning here owning was job so company in applied mapped by
     * @onetomany(mappedby=name of associated prop in owning side so here "myCompany",cascade=CascadeType.ALL)
     * private List<job> and all
     * cascade cyz  comapny bankrut delete record so first need to delete child so jobs or else foreignkey integrity exdception
     */
    
}