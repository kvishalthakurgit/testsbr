package com.example.restdemo.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.example.restdemo.entity.Address;
import com.example.restdemo.entity.Project;
import com.example.restdemo.entity.User;
import com.example.restdemo.exception.ResourceNotFoundException;
import com.example.restdemo.repository.AddressRepository;
import com.example.restdemo.repository.UserRepository;
import com.example.restdemo.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private AddressServiceImpl aimpl;

	@Override
	@Transactional (propagation = Propagation.REQUIRED)
	public User saveUser(User user) {
		User save = userRepository.save(user);
		
		aimpl.findOrCreateAddress(111l, "manual");
		
		return save;
	}

	@Override
	public User updateUser(Long id, User user) {
		try {
		User existing = getUserById(id);
        existing.setName(user.getName());

        if (user.getAddress() != null && user.getAddress().getAddressId() != null) {
        	Address address = addressRepository.findById(user.getAddress().getAddressId())
        	        .orElseThrow(() -> new ResourceNotFoundException("Address not found with ID: " + user.getAddress().getAddressId()));
        	    existing.setAddress(address);
        }

        if (user.getProjects() != null) {
            for (Project p : user.getProjects()) {
                p.setUser(existing);
            }
            existing.setProjects(user.getProjects());
        }

        return userRepository.save(existing);
		}catch (Exception e){
			throw new ResourceNotFoundException("throwing ResourceNotFoundException");
		}
	}

	@Override
	public User getUserById(Long userId) {
		return userRepository.findById(userId).orElse(new User());
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public void deleteUser(Long userId, Long addId) {
		try {
		//addressRepository.deleteById(addId);
		userRepository.deleteById(userId);
		}catch(Exception e) {
			throw new RuntimeException("Something went wrong");
		}
	}

	@Override
	public User updateUserByName(Long id, String usr) {
		User user = getUserById(id);
        user.setName(usr);
        return userRepository.save(user);
	}

}
