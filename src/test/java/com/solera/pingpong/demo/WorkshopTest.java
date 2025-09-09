package com.solera.pingpong.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.solera.pingpong.demo.models.Workshop;

@SpringBootTest
class WorkshopTest {

    @Test
    void shouldSetAndReturnWorkshopInfo() {
        Workshop workshop = new Workshop();
        workshop.setName("Test Workshop");
        workshop.setDescription("This is a test workshop.");

        assertNotNull(workshop);
        assertEquals("Test Workshop", workshop.getName());
        assertEquals("This is a test workshop.", workshop.getDescription());
        assertNull(workshop.getVehicles());
    }
}
