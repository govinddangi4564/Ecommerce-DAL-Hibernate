package com.govind.ecommerce.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.govind.ecommerce.dto.OrderSummaryDTO;
import com.govind.ecommerce.entity.Order;
import com.govind.ecommerce.entity.OrderItem;
import com.govind.ecommerce.entity.Product;
import com.govind.ecommerce.entity.User;
import com.govind.ecommerce.util.HibernateUtil;

public class OrderDao {

	/**
	 * Resolves N+1 Problem using JPQL JOIN FETCH
	 */
	public List<Order> getOrdersForCustomerOptimized(Long customerId) {
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			
			String jpql = "SELECT o FROM Order o " + "JOIN FETCH o.orderItems oi " + "JOIN FETCH oi.product "
					+ "WHERE o.customer.id = :customerId";

			Query<Order> query = s.createQuery(jpql, Order.class);
			query.setParameter("customerId", customerId);

			// By using JOIN FETCH, Hibernate fetches Order, OrderItems, and Product in a
			// single query
			return query.getResultList();
		}
	}

	public List<OrderSummaryDTO> getCustomerOrderSummaries(Long customerId) {
		List<Order> orders = getOrdersForCustomerOptimized(customerId);
		List<OrderSummaryDTO> summaries = new ArrayList<>();

		for (Order order : orders) {
			OrderSummaryDTO dto = new OrderSummaryDTO();
			dto.setOrderId(order.getId());
			dto.setOrderDate(order.getOrderDate());
			dto.setCustomerUsername(order.getCustomer().getUsername());

			List<OrderSummaryDTO.OrderItemSummaryDTO> itemDTOs = new ArrayList<>();
			for (OrderItem item : order.getOrderItems()) {
				OrderSummaryDTO.OrderItemSummaryDTO itemDto = new OrderSummaryDTO.OrderItemSummaryDTO(
						item.getProduct().getName(), item.getQuantity(), item.getPrice());
				itemDTOs.add(itemDto);
			}
			dto.setItems(itemDTOs);
			summaries.add(dto);
		}

		return summaries;
	}

	public void saveOrder(Order order) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			s.persist(order);
			tx.commit();
			
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
		}
	}

	public Long createAndSaveOrder(Long customerId, Map<Long, Integer> productQuantities) {
		Transaction tx = null;
		try (Session s = HibernateUtil.getSessionFactory().openSession()) {
			tx = s.beginTransaction();
			
			User customer = s.get(User.class, customerId);
			
			if (customer == null) {
				System.out.println("Customer not found.");
				
				return null;
			}

			Order order = new Order();
			order.setCustomer(customer);
			order.setOrderDate(new Date());

			for (Map.Entry<Long, Integer> entry : productQuantities.entrySet()) {
				Long productId = entry.getKey();
				Integer quantity = entry.getValue();

				Product product = s.get(Product.class, productId);
				if (product == null) {
					System.out.println("Product ID " + productId + " not found. Skipping.");
					continue;
				}

				OrderItem item = new OrderItem();
				item.setProduct(product);
				item.setQuantity(quantity);
				item.setPrice(product.getPrice());

				order.addOrderItem(item);
			}

			if (order.getOrderItems() != null && !order.getOrderItems().isEmpty()) {
				s.persist(order);
				tx.commit();
				return order.getId();
			} else {
				System.out.println("Order cancelled, no valid items added.");
				tx.rollback();
				return null;
			}
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			e.printStackTrace();
			return null;
		}
	}
}
