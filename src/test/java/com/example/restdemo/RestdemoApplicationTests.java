package com.example.restdemo;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.restdemo.controller.ParkingDetailsController;
import com.example.restdemo.entity.ParkingDetails;
import com.example.restdemo.service.ParkingDetailsService;

@WebMvcTest(ParkingDetailsController.class)
public class RestdemoApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ParkingDetailsService parkingService;

    @Test
    public void testGetById() throws Exception {
        Long id = 1L;

        ParkingDetails dummyParking = new ParkingDetails();
        dummyParking.setParkingId(id);
        dummyParking.setUserId(101L);
        dummyParking.setParkingName("A-Town Lot");
        dummyParking.setParkingRate(50.0);

        when(parkingService.getById(id)).thenReturn(dummyParking);

        mockMvc.perform(get("/api/parking/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.parkingId").value(id))
                .andExpect(jsonPath("$.userId").value(101L))
                .andExpect(jsonPath("$.parkingName").value("A-Town Lot"))
                .andExpect(jsonPath("$.parkingRate").value(50.0));
    }
}

