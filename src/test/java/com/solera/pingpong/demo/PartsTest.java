package com.solera.pingpong.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import com.solera.pingpong.demo.models.Parts;

class PartsTest {
    @Test
    void shouldSetAndReturnPartInfo() {
        Parts parts = new Parts();
        parts.setName("Test Part");
        parts.setDescription("This is a test part.");

        assertNotNull(parts);
        assertEquals("Test Part", parts.getName());
        assertEquals("This is a test part.", parts.getDescription());
        assertNull(parts.getVehicles());
    }
}
