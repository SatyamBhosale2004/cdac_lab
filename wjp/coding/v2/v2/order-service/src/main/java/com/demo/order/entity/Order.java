package com.demo.order.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor

public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String orderNumber; // Human-readable reference like "ORD-1234"
	private String skuCode;
	private String productName;
	private String customerName;
	private int quantity;
	private double totalPrice;

	@Enumerated(EnumType.STRING)
	private OrderStatus status=OrderStatus.PENDING;
	@CreationTimestamp
	private LocalDateTime createdAt;
	public Order(String orderNumber, String skuCode, String productName, String customerName, int quantity,
			double totalPrice) {
		super();
		this.orderNumber = orderNumber;
		this.skuCode = skuCode;
		this.productName = productName;
		this.customerName = customerName;
		this.quantity = quantity;
		this.totalPrice = totalPrice;
	}
	

}
