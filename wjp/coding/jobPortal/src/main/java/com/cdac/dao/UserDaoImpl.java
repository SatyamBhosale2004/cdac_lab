package com.cdac.dao;

import com.cdac.dtos.UserDto;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;
import com.cdac.utils.HibernateUtils;

import java.util.List;

import org.hibernate.*;


public class UserDaoImpl implements UserDao {

	@Override
	public String userSignUp(User newUser) {
		// TODO Auto-generated method stub
		String msg = "User reg is failed"; 
		//1.get hibernate session from sessionfacotry opensession() thhrows hibernateexception here it creates new sess obj(db connec and l1s also) per call and close explicitly via finally or try with res or getcurrentSession throws hibernate exception sess obj if no exisiting ses obj if no obj bound to curr thread or else return exisiting and closes implictly when transc over(ciommit or rollback
		Session session = HibernateUtils.getSessionFactory().getCurrentSession();
		//2. begin hibernate trans via session api transaction begintransaction() throws hibernateexcpetion 
		Transaction tx = session.beginTransaction();
		try {
			//seession api for saving info basically crud	void persist(obj transientenity) throws hibernateexception here trainsent means not skipped it says not yet persistent
			session.persist(newUser);
			tx.commit();
			msg = "user has successfully reg";
		} catch(RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}//re throw since dao layer should knpw basically caller
			throw e;
		}
		return msg;
	}
	
	@Override public User getUserDetailsById(Long userId) {
		User user = null;
		//1 get sessions from sessionfact
		Session session = HibernateUtils.getSessionFactory().getCurrentSession();
		Transaction tx = session.beginTransaction();
		try {
			/*
			 * session api gets entity by its id
			 * Tfind(class<t> entityclass,object entityid)
			 * find -> hibernate select query 
			 * if valid returns persistent entity
			 * if invalid ret null
			 */
			user = session.find(User.class, userId);
			tx.commit();//if not then db connection leak as data still in l1 cache and pooled res still connected
		} catch (RuntimeException e) {
			if(tx!=null) {
				tx.rollback();
			}
			throw e;
		}
		return user;
	}
	
	@Override public List<User> getAllUsers(){
		List<User> users = null;
		String jpql = "select u from User u";
		// 1. Get Session from SessionFactory
				Session session=HibernateUtils.getSessionFactory().getCurrentSession();
				//2. Begin a Tx
				Transaction tx=session.beginTransaction();
				try {
					// 1 create query obj using jpql
					/*
					 * sql vs jpql
					 * table is entity class
					 * col is entity fileds
					 * ? is named in param or just ?
					 * sql -> select * from usres 
					 * jppl -> select u from User u  | from user can do this as well
					 * u alias
					 * u.* means all
					 * 2 create hibernate query obj fromm session api
					 * query<t> createQuery(string jpql, class <t> resultClass)
					 * 3 execute if no in parameter
					 * list<t> getResultList() returns persistent entites from db
					 */
					users = session.createQuery(jpql,User.class)
							.getResultList();
					tx.commit();
				} catch (RuntimeException e) {
					if(tx != null)
					{
						tx.rollback();
					}
					//re throw the exception to the caller
					throw e;
				}
		return users;
	}
	
	@Override public User userSignIn(String email,String password) {
		User user = null;
		String jpql = "select u from User u where u.email = :em and u.password = :pass";
		// 1. Get Session from SessionFactory
				Session session=HibernateUtils.getSessionFactory().getCurrentSession();
				//2. Begin a Tx
				Transaction tx=session.beginTransaction();
				try {
					/*
					 * to set named in param -> method of query 
					 * public query<t> setParam(String paramname,object value)
					 * to access single res query api
					 * public T getSignleResult()
					 * t is enitty type this api exe single query and return t in case of sucess in case of no res thorws noresultexception in case of mult res throws nonuniqueexcepton
					 * in case of dml and not select throws illegalstateexception
					 * 
					 * public T uniqueResult()
					 * in case of no res returns null
					 * 
					 * in jdbc setstring setint setboolean and all returned void as return type so cant do function chaining 
					 */
					user = session.createQuery(jpql,User.class)
							.setParameter("em",email)
							.setParameter("pass",password)
							.getSingleResult();
					tx.commit();
				} catch (RuntimeException e) {
					if(tx != null)
					{
						tx.rollback();
					}
					//re throw the exception to the caller
					throw e;
				}

		return user;
	}
	
	@Override public String deleteUserByEmail(String email) {
		User user = null;
		String msg="";
		String jpql= "select u from User u where u.email=:em";
		// 1. Get Session from SessionFactory
				Session session=HibernateUtils.getSessionFactory().getCurrentSession();
				//2. Begin a Tx
				Transaction tx=session.beginTransaction();
				try {
					/*
					 * session api
					 * void remove(Object persistenceEntity)
					 */
					user = session.createQuery(jpql,User.class)
							.setParameter("em", email)
							.getSingleResult();
					session.remove(user);
					tx.commit();
					msg = "user deleted";
				} catch (RuntimeException e) {
					if(tx != null)
					{
						tx.rollback();
					}
					//re throw the exception to the caller
					throw e;
				}

		return msg;
	}

	

	@Override
	public List<UserDto> getSelectedUserDetails(UserRole role) {
		List<UserDto> list = null;
		//statemetn block
		String jpql = """
				select 
				new com.cdac.dtos.UserDto
				(u.userId,u.fullName,u.phone,u.regAmount) 
				from User u where u.role=:rl
				""";
		// TODO Auto-generated method stub
		// 1. Get Session from SessionFactory
				Session session=HibernateUtils.getSessionFactory().getCurrentSession();
				//2. Begin a Tx
				Transaction tx=session.beginTransaction();
				try {
					list=session.createQuery(jpql,UserDto.class)
							.setParameter("rl", role)
							.getResultList();
					tx.commit();
				} catch (RuntimeException e) {
					if(tx != null)
					{
						tx.rollback();
					}
					//re throw the exception to the caller
					throw e;
				}
		return list;
	}
	
	@Override
	public String applyDiscountInRegAmount(UserRole role,int discount) {
		String jpql ="""
				update User u set u.regAmount=u.regAmount-:disc 
				where u.role=:rl 
				""";
		String msg ="bulk updataion failed";
		// TODO Auto-generated method stub
		// 1. Get Session from SessionFactory
				Session session=HibernateUtils.getSessionFactory().getCurrentSession();
				//2. Begin a Tx
				Transaction tx=session.beginTransaction();
				try {
					int count  = session.createMutationQuery(jpql)
								.setParameter("disc",discount)
								.setParameter("rl",role)
								.executeUpdate();
					tx.commit();
					msg = "bulk update success total "+count+" updation";
				} catch (RuntimeException e) {
					if(tx != null)
					{
						tx.rollback();
					}
					//re throw the exception to the caller
					throw e;
				}
		return msg;
	}
	

}
