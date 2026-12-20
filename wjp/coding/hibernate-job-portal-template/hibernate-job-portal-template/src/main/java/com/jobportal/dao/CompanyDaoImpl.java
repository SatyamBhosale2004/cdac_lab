package com.jobportal.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.jobportal.entities.Company;
import com.jobportal.utils.HibernateUtils;

public class CompanyDaoImpl implements CompanyDao {

	@Override
	public Company getCompanyDetailsById(Long companyId) {
		// TODO Auto-generated method stub
		Company company = null;
		Session session = HibernateUtils.getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			company = session.find(Company.class,companyId);
			//company - persist
			//access in l1
			company.getJobs().size();//will get from company then jobs so laziness give up select on job
			tx.commit();
		}catch (RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return company;
	}
	
	@Override
	public Company getCompanyDetailsByIdWithJoinFetch(Long companyId) {
		// TODO Auto-generated method stub
		Company company = null;
		String jpql = """
				select c from Company c left join fetch c.jobs where c.id=:cid
				""";
		Session session = HibernateUtils.getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			company = session.createQuery(jpql, Company.class)
					.setParameter("cid",companyId)
					.getSingleResult();
			tx.commit();
		}catch (RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return company;
	}

}
