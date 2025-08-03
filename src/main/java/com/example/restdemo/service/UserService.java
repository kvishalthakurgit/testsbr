package com.example.restdemo.service;

import java.util.List;

import com.example.restdemo.entity.User;

public interface UserService {
	User saveUser(User users);
	User updateUser(Long userId, User users);
	User updateUserByName(Long userId, String usr);
	User getUserById(Long userId);
	List<User> getAllUsers();
	void deleteUser(Long userId, Long addId);
}
