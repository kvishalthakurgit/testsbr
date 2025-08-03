package com.example.restdemo.service;

import java.util.List;

import com.example.restdemo.dto.CustomerTransactionDto;
import com.example.restdemo.entity.Customer;

public interface CustomerService {
	public Customer saveCustomer(Customer customer);
	public Customer updateCustomer();
	public Customer getCustomerById();
	public CustomerTransactionDto getCustomerTransById(int id);
	public List<CustomerTransactionDto> getAllCustomers();
	public void deleteCustomerById();
}
