package com.example.restdemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.restdemo.dto.CustomerTransactionDto;
import com.example.restdemo.entity.Customer;
import com.example.restdemo.entity.Transaction;
import com.example.restdemo.service.CustomerService;

@RestController
@RequestMapping(value = "/api/customer")
public class CustomerController {

	@Autowired
	CustomerService customerService;
	
	@PostMapping
	public ResponseEntity<Customer> saveCustomer(@RequestBody Customer customer) {
		List<Transaction> transactions = customer.getTransactions();
		if(transactions!=null) {
			for(Transaction trn:transactions) {
				trn.setCust(customer);
			}
		}
		Customer saveCustomer = customerService.saveCustomer(customer);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveCustomer);
	}
	
	@GetMapping
	public ResponseEntity<List<CustomerTransactionDto>> getAllCustomerTrnDetails() {
		return new ResponseEntity<List<CustomerTransactionDto>>(customerService.getAllCustomers(),HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/{custId}")
	public ResponseEntity<CustomerTransactionDto> getCustomeTrnDetailsById(@PathVariable("custId") int id) {
		return new ResponseEntity<CustomerTransactionDto>(customerService.getCustomerTransById(id),HttpStatus.ACCEPTED);
	}
}
