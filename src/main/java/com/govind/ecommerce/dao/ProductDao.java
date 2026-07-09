package com.govind.ecommerce.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.govind.ecommerce.entity.Category;
import com.govind.ecommerce.entity.Product;
import com.govind.ecommerce.util.HibernateUtil;

public class ProductDao {

	public boolean saveProductToCategory(Product pro, Long categoryId) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();

			Category cat = s.get(Category.class, categoryId);
			if (cat == null) {
				return false;
			}

			cat.addProduct(pro); // Helper Method
			s.persist(cat); // Cascades to product
			tx.commit();

			return true;

		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();

			return false;
		}
	}

	/**
	 * Demonstrates Batch Processing for inserting a large number of products. The
	 * batch size should match the property 'hibernate.jdbc.batch_size' (e.g., 50).
	 */
	public void saveProductsInBatch(List<Product> pro) {
		int batchSize = 50; // Match the configuration in hibernate.cfg.xml
		Transaction tx = null;

		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();

			for (int i = 0; i < pro.size(); i++) {
				s.persist(pro.get(i));

				// Flush and clear the session periodically to manage memory and execute batch
				if (i > 0 && i % batchSize == 0) {
					s.flush();
					s.clear();
				}
			}

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		}
	}

	public Product getProduct(Long id) {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			return s.get(Product.class, id);
		}
	}

	public List<Product> getProductsPaginated(int pageNumber, int pageSize) {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			
			Query<Product> query = s.createQuery("FROM Product p ORDER BY p.id", Product.class);
			query.setFirstResult((pageNumber - 1) * pageSize);
			query.setMaxResults(pageSize);
			
			return query.getResultList();
		}
	}

	/**
	 * Soft delete demonstration. Calling remove will actually execute
	 * the @SQLDelete statement on the entity.
	 */
	public void deleteProduct(Long id) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			
			Product pro = s.get(Product.class, id);
			if (pro != null) {
				s.remove(pro); // Executes UPDATE products SET active = false WHERE id=?
			}
			tx.commit();
			
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		}
	}
}
