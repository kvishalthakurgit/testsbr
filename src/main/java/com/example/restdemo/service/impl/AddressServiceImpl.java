package com.example.restdemo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.example.restdemo.entity.Address;
import com.example.restdemo.repository.AddressRepository;
import com.example.restdemo.service.AddressService;

@Service
public class AddressServiceImpl implements AddressService{

	@Autowired
	private AddressRepository addressRepository;
	
	@Override
	public Address findAddressById(Long id) {
		Address add = addressRepository.findById(id).orElseThrow(()-> new RuntimeException("Address not found with ID: " + id));
		return add;
	}
	
	@Override
	@Transactional (propagation = Propagation.REQUIRES_NEW)
	public Address findOrCreateAddress(Long id, String addressName) {
	    return addressRepository.findById(id).orElseGet(() -> {
	        Address newAddress = new Address();
	        //newAddress.setAddressId(id);
	        newAddress.setAddressName(addressName);
	        return addressRepository.save(newAddress);
	    });
	}
}
