package com.example.restdemo.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.restdemo.dto.CustomerTransactionDto;
import com.example.restdemo.entity.Customer;
import com.example.restdemo.repository.CustomerRepository;
import com.example.restdemo.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public Customer saveCustomer(Customer customer) {
		return customerRepository.save(customer);
	}

	@Override
	public Customer updateCustomer() {
		return null;
	}

	@Override
	public Customer getCustomerById() {
		return null;
	}

	@Override
	public List<CustomerTransactionDto> getAllCustomers() {
		List<Object[]> customerTransactionDetails = customerRepository.getCustomerTransactionDetailsNative();
		
		List<CustomerTransactionDto> collect = customerTransactionDetails.stream().map(obj->{
			CustomerTransactionDto customerTransactionDto = new CustomerTransactionDto(
			        ((Number) obj[0]).intValue(),
			        (String) obj[1],
			        ((Number) obj[2]).intValue());
		return customerTransactionDto;
		}
		).collect(Collectors.toList());
		
		return collect;
	}

	@Override
	public void deleteCustomerById() {
		
	}

	@Override
	public CustomerTransactionDto getCustomerTransById(int custId) {
List<Object[]> customerTransactionDetails = customerRepository.getCustomerTransactionDetailsNativeById(custId);
		
		List<CustomerTransactionDto> collect = customerTransactionDetails.stream().map(obj->{
			CustomerTransactionDto customerTransactionDto = new CustomerTransactionDto(
			        ((Number) obj[0]).intValue(),
			        (String) obj[1],
			        ((Number) obj[2]).intValue());
		return customerTransactionDto;
		}
		).collect(Collectors.toList());
		
		return collect.get(0);
	}

}
