package com.govind.ecommerce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.govind.ecommerce.entity.User;
import com.govind.ecommerce.util.HibernateUtil;

public class UserDao {
	
	public boolean saveUser(User us) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			s.persist(us);
			tx.commit();

			return true;

		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();

			return false;
		}
	}

	public User getUser(Long id) {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			return s.get(User.class, id);
		}
	}
}