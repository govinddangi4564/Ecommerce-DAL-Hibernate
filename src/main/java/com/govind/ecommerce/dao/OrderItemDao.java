package com.govind.ecommerce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.govind.ecommerce.entity.OrderItem;
import com.govind.ecommerce.util.HibernateUtil;

public class OrderItemDao {
	
	public void saveOrderItem(OrderItem orderItem) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			s.persist(orderItem);
			tx.commit();
			
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}
	}

	public OrderItem getOrderItem(Long id) {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			return s.get(OrderItem.class, id);
		}
	}
}