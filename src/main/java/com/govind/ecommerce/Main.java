package com.govind.ecommerce;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.govind.ecommerce.dao.CategoryDao;
import com.govind.ecommerce.dao.OrderDao;
import com.govind.ecommerce.dao.ProductDao;
import com.govind.ecommerce.dao.UserDao;
import com.govind.ecommerce.dto.OrderSummaryDTO;
import com.govind.ecommerce.entity.Category;
import com.govind.ecommerce.entity.CustomerProfile;
import com.govind.ecommerce.entity.Product;
import com.govind.ecommerce.entity.User;
import com.govind.ecommerce.util.HibernateUtil;

public class Main {

	public static void main(String[] args) {

		OrderDao orderDao = new OrderDao();
		Scanner sc = new Scanner(System.in);

		boolean running = true;
		while (running) {
			System.out.println("\n----------- Main Section -----------");
			System.out.println("1. Category Section : ");
			System.out.println("2. Product Section : ");
			System.out.println("3. User Section : ");
			System.out.println("4. Order Section : ");
			System.out.println("5. Exit..");

			String choice = sc.nextLine().trim();

			switch (choice) {

			case "1" -> {
				boolean inCategoryMenu = true;

				while (inCategoryMenu) {
					System.out.println("1. Create Category");
					System.out.println("2. View All Categories");
					System.out.println("3. Delete Category");
					System.out.println("4. Update Category");
					System.out.println("5. Previous Menu");

					int op = sc.nextInt();
					sc.nextLine();

					switch (op) {
					case 1 -> createCategory(sc);

//					case 2 -> viewAllCategories();

//				    case 3 -> deleteCategories(sc);

//				    case 4 -> updateCategories(sc);

					case 5 -> inCategoryMenu = false;

					default -> System.out.println("Invalid option.");
					}
				}
			}

			case "2" -> {
				boolean inProductMenu = true;

				while (inProductMenu) {
					System.out.println("1. Create Product");
					System.out.println("2. View All Products");
					System.out.println("3. Delete Product");
					System.out.println("4. Update Product");
					System.out.println("5. Previous Menu");

					int op = sc.nextInt();
					sc.nextLine();

					switch (op) {
					case 1 -> createProduct(sc);

					case 2 -> viewProductsPaginated(sc);

//				    case 3 -> deleteProduct(sc);

//				    case 4 -> updateProduct(sc);

					case 5 -> inProductMenu = false;

					default -> System.out.println("Invalid option.");
					}
				}
			}

			case "3" -> {
				boolean inUserMenu = true;

				while (inUserMenu) {
					System.out.println("1. Create User");
					System.out.println("2. View All Users");
					System.out.println("3. Delete User");
					System.out.println("4. Update User");
					System.out.println("5. Previous Menu");

					int op = sc.nextInt();
					sc.nextLine();

					switch (op) {
					case 1 -> createUser(sc);

					case 2 -> viewAllUsers();

//				    case 3 -> deleteUser(sc);

//				    case 4 -> updateUser(sc);

					case 5 -> inUserMenu = false;

					default -> System.out.println("Invalid option.");
					}
				}
			}

			case "4" -> {

				boolean inOrderMenu = true;

				while (inOrderMenu) {
					System.out.println("1. Create Order");
					System.out.println("2. View All Orders");
					System.out.println("3. View Orders By User(Customer) Id");
					System.out.println("4. Delete Orders");
					System.out.println("5. Previous Menu");

					int op = sc.nextInt();
					sc.nextLine();

					switch (op) {
					case 1 -> createOrder(sc);

//					case 2 -> viewAllOrders();

					case 3 -> {
						System.out.print("Enter Customer ID to view orders: ");
						try {
							Long customerId = Long.parseLong(sc.nextLine().trim());
							printCustomerOrders(orderDao, customerId);
						} catch (NumberFormatException e) {
							System.out.println("Invalid customer ID.");
						}
					}

//				    case 3 -> deleteOrder(sc);

//				    case 4 -> updateOrder(sc);

					case 5 -> inOrderMenu = false;

					default -> System.out.println("Invalid option.");
					}
				}

			}

			case "5" -> {
				running = false;
				System.out.println("Exit...");
			}

			default -> System.out.println("Invalid option. Please try again.");
			}
		}

		sc.close();
		HibernateUtil.shutdown();
		System.out.println("Application finished.");
	}

	private static void createCategory(Scanner scanner) {
		System.out.print("Enter Category Name: ");
		String name = scanner.nextLine();

		Category category = new Category();
		category.setName(name);

		CategoryDao categoryDao = new CategoryDao();
		boolean success = categoryDao.saveCategory(category);

		if (success) {
			System.out.println("Category created successfully with ID: " + category.getId());
		} else {
			System.out.println("Failed to create category.");
		}
	}

	private static void createProduct(Scanner scanner) {
		try {
			System.out.print("Enter Product Name: ");
			String name = scanner.nextLine();

			System.out.print("Enter Description: ");
			String description = scanner.nextLine();

			System.out.print("Enter Price: ");
			BigDecimal price = new BigDecimal(scanner.nextLine());

			System.out.print("Enter Stock Quantity: ");
			int stock = Integer.parseInt(scanner.nextLine());

			System.out.print("Enter Category ID: ");
			Long categoryId = Long.parseLong(scanner.nextLine());

			Product product = new Product();
			product.setName(name);
			product.setDescription(description);
			product.setPrice(price);
			product.setStockQuantity(stock);

			ProductDao productDao = new ProductDao();
			boolean success = productDao.saveProductToCategory(product, categoryId);

			if (success) {
				System.out.println("Product created successfully with ID: " + product.getId());
			} else {
				System.out.println("Failed to create product. Ensure category ID exists.");
			}
		} catch (NumberFormatException e) {
			System.out
					.println("Invalid number format. Please enter numerical values for price, stock, and category ID.");
		}
	}

	private static void createUser(Scanner scanner) {
		System.out.print("Enter Username: ");
		String username = scanner.nextLine();

		System.out.print("Enter Password: ");
		String password = scanner.nextLine();

		System.out.print("Enter Email: ");
		String email = scanner.nextLine();

		System.out.print("Enter Name: ");
		String name = scanner.nextLine();

		System.out.print("Enter Address: ");
		String address = scanner.nextLine();

		System.out.print("Enter Phone Number: ");
		String phone = scanner.nextLine();

		User user = new User();
		user.setUsername(username);
		user.setPassword(password);
		user.setEmail(email);

		CustomerProfile profile = new CustomerProfile();
		profile.setName(name);
		profile.setAddress(address);
		profile.setPhoneNumber(phone);

		user.setCustomerProfile(profile);
		profile.setUser(user);

		UserDao userDao = new UserDao();
		boolean success = userDao.saveUser(user);
		if (success) {
			System.out.println("User created successfully with ID: " + user.getId());
		} else {
			System.out.println("Failed to create user. Ensure username/email are unique.");
		}
	}

	private static void viewAllUsers() {
		UserDao userDao = new UserDao();
		List<User> users = userDao.getAllUser();

		if (users.isEmpty()) {
			System.out.println("No Users Available.");
		} else {
			for (User us : users) {
				System.out.println("ID: " + us.getId() + " | Name: " + us.getCustomerProfile().getName() + " | Phone: "
						+ us.getCustomerProfile().getPhoneNumber() + " | Email: " + us.getEmail() + " | Address: "
						+ us.getCustomerProfile().getAddress());
			}
		}
	}

	private static void createOrder(Scanner scanner) {
		System.out.print("Enter Customer ID: ");
		Long customerId;
		try {
			customerId = Long.parseLong(scanner.nextLine());
		} catch (NumberFormatException e) {
			System.out.println("Invalid Customer ID format.");
			return;
		}

		Map<Long, Integer> productQuantities = new HashMap<>();
		boolean addMore = true;
		while (addMore) {
			System.out.print("Enter Product ID to add: ");
			try {
				Long productId = Long.parseLong(scanner.nextLine());
				System.out.print("Enter Quantity: ");
				int quantity = Integer.parseInt(scanner.nextLine());

				productQuantities.put(productId, quantity);

				System.out.println("Product queued for order.");

			} catch (NumberFormatException e) {
				System.out.println("Invalid number format.");
			}

			System.out.print("Add another product? (y/n): ");
			String ans = scanner.nextLine();
			if (!ans.equalsIgnoreCase("y")) {
				addMore = false;
			}
		}

		OrderDao orderDao = new OrderDao();
		Long orderId = orderDao.createAndSaveOrder(customerId, productQuantities);

		if (orderId != null) {
			System.out.println("Order created successfully with ID: " + orderId);
		} else {
			System.out.println("Failed to create order.");
		}
	}

	private static void printCustomerOrders(OrderDao orderDao, Long customerId) {
		System.out.println("\n--- Fetching Orders for Customer ID: " + customerId + " ---\n");
		List<OrderSummaryDTO> summaries = orderDao.getCustomerOrderSummaries(customerId);

		if (summaries.isEmpty()) {
			System.out.println("No orders found for this customer.");
			return;
		}

		for (OrderSummaryDTO summary : summaries) {
			System.out.println("Order ID: " + summary.getOrderId() + " | Date: " + summary.getOrderDate());
			System.out.println("Customer: " + summary.getCustomerUsername());
			System.out.println("Items:");
			for (OrderSummaryDTO.OrderItemSummaryDTO item : summary.getItems()) {
				System.out.println("  - " + item.getProductName() + " | Qty: " + item.getQuantity() + " | Price: $"
						+ item.getPrice());
			}
			System.out.println("--------------------------------------------------");
		}
	}

	private static void viewProductsPaginated(Scanner scanner) {
		System.out.println("\n--- View Products (Paginated) ---");
		try {
			System.out.print("Enter Page Number (e.g. 1): ");
			int pageNumber = Integer.parseInt(scanner.nextLine());

			System.out.print("Enter Page Size (e.g. 5): ");
			int pageSize = Integer.parseInt(scanner.nextLine());

			if (pageNumber < 1 || pageSize < 1) {
				System.out.println("Page number and size must be at least 1.");
				return;
			}

			ProductDao productDao = new ProductDao();
			List<Product> products = productDao.getProductsPaginated(pageNumber, pageSize);

			if (products.isEmpty()) {
				System.out.println("No products found on page " + pageNumber);
			} else {
				for (Product p : products) {
					System.out.println("ID: " + p.getId() + " | Name: " + p.getName() + " | Price: " + p.getPrice()
							+ " | Stock: " + p.getStockQuantity());
				}
			}
		} catch (NumberFormatException e) {
			System.out.println("Invalid number format. Please enter valid integers.");
		}
	}
}
