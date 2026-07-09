package com.govind.ecommerce.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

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

	public List<User> getAllUser() {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			Query<User> query = s.createQuery("FROM User", User.class);

			return query.getResultList();
		}
	}
}