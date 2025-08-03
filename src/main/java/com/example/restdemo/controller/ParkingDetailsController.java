package com.example.restdemo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.restdemo.entity.ParkingDetails;
import com.example.restdemo.service.ParkingDetailsService;

@RestController
@RequestMapping("/api/parking")
public class ParkingDetailsController {

    @Autowired
    private ParkingDetailsService parkingService;

    @PostMapping
    public ResponseEntity<ParkingDetails> create(@RequestBody ParkingDetails parking) {
        return ResponseEntity.ok(parkingService.save(parking));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParkingDetails> update(@PathVariable Long id, @RequestBody ParkingDetails parking) {
        return ResponseEntity.ok(parkingService.update(id, parking));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParkingDetails> getById(@PathVariable Long id) {
        return ResponseEntity.ok(parkingService.getById(id));
    }

    @GetMapping("/find_all")
    public ResponseEntity<List<ParkingDetails>> getAll() {
        return ResponseEntity.ok(parkingService.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        parkingService.delete(id);
        return ResponseEntity.ok("Deleted parking with ID: " + id);
    }
    
    @GetMapping(value = "/by_parking_name")
    public ResponseEntity<List<ParkingDetails>> getByParkingName(@RequestParam String name) {
        return ResponseEntity.ok(parkingService.getByParkingName(name));
    }

    @GetMapping(value = "/by_parking_name_user_id")
    public ResponseEntity<ParkingDetails> getByParkingNameAndUserId(
            @RequestParam String name,
            @RequestParam Long userId) {
        return ResponseEntity.ok(parkingService.getByParkingNameAndUserId(name, userId));
    }

    @GetMapping(value = "/by_parking_containing")
    public ResponseEntity<List<ParkingDetails>> getByParkingNameContaining(@RequestParam String name) {
        return ResponseEntity.ok(parkingService.getByParkingNameContaining(name));
    }
}

