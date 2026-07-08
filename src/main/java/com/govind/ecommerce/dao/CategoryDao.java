package com.govind.ecommerce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.govind.ecommerce.entity.Category;
import com.govind.ecommerce.util.HibernateUtil;

public class CategoryDao {

	public boolean saveCategory(Category cat) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			s.persist(cat);
			tx.commit();

			return true;

		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();

			return false;
		}
	}

	public Category getCategory(Long id) {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			return s.get(Category.class, id);
		}
	}
}
