package com.demo.order.custom_exceptions;

public class InsufficientStockException extends RuntimeException {
	public InsufficientStockException(String mesg) {
		super(mesg);
	}
}
