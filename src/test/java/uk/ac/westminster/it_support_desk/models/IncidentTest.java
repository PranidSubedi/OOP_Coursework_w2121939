package uk.ac.westminster.it_support_desk.models;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class IncidentTest {

    @Test
    void shouldRejectNegativeId (){
        Incident incident1 = new Incident(
                null, true,
                "Cannot access company email",
                "User cannot log in to their company email account.",
                LocalDateTime.now().plusHours(4),
                1L, 1L,
                "HIGH",
                "Email Server", 5, "Medium");

        assertThrows(IllegalArgumentException.class, ()-> incident1.setSupportRequestId(-1L));
    }

    @Test
    void shouldRejectInvalidPriority () {
        Incident incident1 = new Incident(
                null, true,
                "Cannot access company email",
                "User cannot log in to their company email account.",
                LocalDateTime.now().plusHours(4),
                1L, 1L,
                "HIGH",
                "Email Server", 5, "Medium");

        assertThrows(IllegalArgumentException.class, ()-> incident1.setPriority("Hello"));
    }

    @Test
    void shouldUpdateIdWhenValid () {

        Incident incident1 = new Incident(
                null, true,
                "Cannot access company email",
                "User cannot log in to their company email account.",
                LocalDateTime.now().plusHours(4),
                1L, 1L,
                "HIGH",
                "Email Server", 5, "Medium");

        incident1.setSupportRequestId(22L);
        assertEquals(22L, incident1.getSupportRequestId());
    }
}