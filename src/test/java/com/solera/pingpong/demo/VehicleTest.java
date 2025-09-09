package com.solera.pingpong.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.solera.pingpong.demo.models.Vehicles;

@SpringBootTest
class VehicleTest {

    @Test
    void shouldSetAndReturnVehicleInfo() {
        Vehicles vehicle = new Vehicles();
        vehicle.setModel("Test Vehicle");
        vehicle.setBrand("Test Brand");
        vehicle.setVehicleYear(2023);
        vehicle.setColor("Test Color");
        vehicle.setVin("1234567890");

        assertNotNull(vehicle);
        assertEquals("Test Vehicle", vehicle.getModel());
        assertEquals("Test Brand", vehicle.getBrand());
        assertEquals(2023, vehicle.getVehicleYear());
        assertEquals("Test Color", vehicle.getColor());
        assertEquals("1234567890", vehicle.getVin());
        assertNull(vehicle.getParts());
    }
}
