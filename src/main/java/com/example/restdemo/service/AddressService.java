package com.example.restdemo.service;

import com.example.restdemo.entity.Address;

public interface AddressService {
	Address findAddressById(Long id);
	Address findOrCreateAddress(Long id, String addressName);
}
