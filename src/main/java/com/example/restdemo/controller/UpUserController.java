package com.example.restdemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.restdemo.entity.Address;
import com.example.restdemo.entity.Project;
import com.example.restdemo.entity.User;
import com.example.restdemo.service.AddressService;
import com.example.restdemo.service.UserService;

@RestController
@RequestMapping("/up/users")
public class UpUserController {

	@Autowired
	private UserService userService;
	
	@Autowired
	private AddressService addressService;
	
	@PostMapping
	public ResponseEntity<User> saveUser(@RequestBody User user) {
		
		if (user.getAddress() != null && user.getAddress().getAddressId() != null) {
			Address findAddressById = addressService.findOrCreateAddress(user.getAddress().getAddressId(), user.getAddress().getAddressName());
	        user.setAddress(findAddressById);
	    } else {
	        //throw new RuntimeException("Address ID is required to reuse existing address.");
	    }
		
		if (user.getProjects() != null) {
	        for (Project p : user.getProjects()) {
	            p.setUser(user);
	        }
	    }
	    User saveUser = userService.saveUser(user);
	    
	    HttpHeaders headers = new HttpHeaders();
	    headers.setLocation(ServletUriComponentsBuilder
	            .fromCurrentRequest()
	            .path("/{id}")
	            .buildAndExpand(saveUser.getId())
	            .toUri());
	    headers.add("X-App-Info", "Train Booking System");
	    headers.add("X-Created-By", "Spring Boot App");
	    
		//return ResponseEntity.status(HttpStatus.CREATED).body(saveUser);
	    return new ResponseEntity<User>(saveUser,headers,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getAllUsers(){
		List<User> allUsers = userService.getAllUsers();
		return new ResponseEntity<List<User>>(allUsers,HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
	
	@PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }
	
    @PatchMapping("/{id}")
    public User updateUserName(@PathVariable Long id, @RequestParam String name) {
        return userService.updateUserByName(id, name);
    }
    
    @DeleteMapping("/{id}/{addressId}")
    public String deleteUser(@PathVariable Long id,@PathVariable Long addressId) {
        userService.deleteUser(id,addressId);
        return "User with ID " + id + " deleted successfully.";
    }
    
    @DeleteMapping
    public String deleteUser1(@RequestParam Long id
    		,@RequestParam(name="ad_id", required = true, defaultValue = "100") Long addressId) {
        userService.deleteUser(id,addressId);
        return "User with ID " + id + " deleted successfully.";
    }
}
