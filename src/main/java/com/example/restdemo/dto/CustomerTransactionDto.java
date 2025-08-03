package com.example.restdemo.dto;

public class CustomerTransactionDto {
	private int customerId;
	private String customerName;
	private long transCount;
	public CustomerTransactionDto(int customerId, String customerName, long transCount) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.transCount = transCount;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public long getTransCount() {
		return transCount;
	}
	public void setTransCount(long transCount) {
		this.transCount = transCount;
	}
	
	
	
}
