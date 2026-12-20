package com.jobportal.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jobportal.entities.Company;
import com.jobportal.utils.HibernateUtils;

public class CompanyDaoImpl implements CompanyDao {

	@Override
	public Company getCompanyDetailsById(Long companyId) {
		Company company=null;
		Session session = HibernateUtils.getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			company=session.find(Company.class, companyId);
			//company - persistent
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			throw e;
		}
		return company;//DETACHED state
	}

}
