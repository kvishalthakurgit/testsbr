package com.example.restdemo.service.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.restdemo.entity.ParkingDetails;
import com.example.restdemo.repository.ParkingDetailsRepository;
import com.example.restdemo.service.ParkingDetailsService;

@Service
public class ParkingDetailsServiceImpl implements ParkingDetailsService {

    @Autowired
    private ParkingDetailsRepository parkingDetailsRepository;

    @Override
    public ParkingDetails save(ParkingDetails parking) {
        return parkingDetailsRepository.save(parking);
    }

    @Override
    public ParkingDetails update(Long id, ParkingDetails parking) {
        ParkingDetails existing = parkingDetailsRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Parking not found with ID: " + id));

        existing.setParkingName(parking.getParkingName());
        existing.setParkingRate(parking.getParkingRate());
        existing.setUserId(parking.getUserId());

        return parkingDetailsRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        parkingDetailsRepository.deleteById(id);
    }

    @Override
    public ParkingDetails getById(Long id) {
        return parkingDetailsRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Parking not found with ID: " + id));
    }

    @Override
    public List<ParkingDetails> getAll() {
        return parkingDetailsRepository.findAll();
    }

	@Override
	public List<ParkingDetails> getByParkingName(String name) {
		 return parkingDetailsRepository.findByParkingName(name);
	}

	@Override
	public ParkingDetails getByParkingNameAndUserId(String name, Long userId) {
		return parkingDetailsRepository.findByParkingNameAndUserId(name, userId);
	}

	@Override
	public List<ParkingDetails> getByParkingNameContaining(String name) {
		 return parkingDetailsRepository.findByParkingNameContaining(name);
	}
}

