package com.govind.ecommerce.dto;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderSummaryDTO {
	private Long orderId;
	private Date orderDate;
	private String customerUsername;
	private List<OrderItemSummaryDTO> items;

	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public static class OrderItemSummaryDTO {
		private String productName;
		private int quantity;
		private BigDecimal price;
	}
}
