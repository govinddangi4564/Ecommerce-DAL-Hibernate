package com.govind.ecommerce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.govind.ecommerce.entity.Cart;
import com.govind.ecommerce.util.HibernateUtil;

public class CartDao {
	
	public void saveCart(Cart ca) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			s.persist(ca);
			tx.commit();
			
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}
	}

	public Cart getCart(Long id) {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			return s.get(Cart.class, id);
		}
	}
}
