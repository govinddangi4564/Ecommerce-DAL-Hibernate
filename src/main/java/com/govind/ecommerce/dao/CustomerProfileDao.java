package com.govind.ecommerce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.govind.ecommerce.entity.CustomerProfile;
import com.govind.ecommerce.util.HibernateUtil;

public class CustomerProfileDao {
	
	public void saveCustomerProfile(CustomerProfile p) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			s.persist(p);
			tx.commit();
			
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}
	}

	public CustomerProfile getCustomerProfile(Long id) {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			return s.get(CustomerProfile.class, id);
		}
	}
}
