package com.example.restdemo.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity(name="ParkingDetails")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParkingDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long parkingId;

    private Long userId;

    private String parkingName;

    private Double parkingRate;
}

