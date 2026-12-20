package com.jobportal.dao;

import com.jobportal.entities.Company;

public interface CompanyDao {
//get company details by its id
	Company getCompanyDetailsById(Long companyId);
}
