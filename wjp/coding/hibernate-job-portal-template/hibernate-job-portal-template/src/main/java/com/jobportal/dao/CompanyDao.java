package com.jobportal.dao;

import com.jobportal.entities.Company;

public interface CompanyDao {
//get company details by id
	Company getCompanyDetailsById(Long companyId);
	//for testing join fetch
	Company getCompanyDetailsByIdWithJoinFetch(Long companyId);
}
