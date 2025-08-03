package com.example.restdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restdemo.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{
	
}
