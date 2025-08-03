package com.example.restdemo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.restdemo.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer>{
	@Query(
			value="select c.customer_id, c.customer_name, sum(t.trans_amount) from customer c join transaction t on c.customer_id = t.customer_id group by c.customer_id, c.customer_name",
			nativeQuery=true)
	List<Object[]> getCustomerTransactionDetailsNative_V();
	
	@Query("select c.customerId, c.customerName, sum(t.transAmount) from Customer c join c.transactions t group by c.customerId, c.customerName")
	List<Object[]> getCustomerTransactionDetailsNative();
	
	@Query("select c.customerId, c.customerName, count(t.transAmount) from Customer c join c.transactions t where c.customerId = :custId group by c.customerId, c.customerName")
	List<Object[]> getCustomerTransactionDetailsNativeById(@Param("custId") int custId);
}
