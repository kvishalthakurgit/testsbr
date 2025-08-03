package com.example.restdemo.service;

import java.util.List;

import com.example.restdemo.entity.ParkingDetails;

public interface ParkingDetailsService {
    ParkingDetails save(ParkingDetails parking);
    ParkingDetails update(Long id, ParkingDetails parking);
    void delete(Long id);
    ParkingDetails getById(Long id);
    List<ParkingDetails> getAll();
    
    List<ParkingDetails> getByParkingName(String name);
    ParkingDetails getByParkingNameAndUserId(String name, Long userId);
    List<ParkingDetails> getByParkingNameContaining(String name);
}
