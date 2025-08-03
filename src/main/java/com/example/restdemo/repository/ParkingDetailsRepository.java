package com.example.restdemo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.restdemo.entity.ParkingDetails;

public interface ParkingDetailsRepository extends JpaRepository<ParkingDetails, Long> {
	
	@Query("select p from ParkingDetails p where p.parkingName like %:name%")
	List<ParkingDetails> findByParkingNameContaining(@Param("name") String name);
	ParkingDetails findByParkingNameAndUserId(String name, Long userId);
	List<ParkingDetails> findByParkingName(String name);
}