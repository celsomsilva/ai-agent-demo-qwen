package com.celso.agentdemo;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;



/**
 * EventTest
 *
 * Unit tests for the Event class.
 *
 * These tests verify:
 * - successful object creation
 * - event metadata representation
 * - correct field initialization
 */
 
class EventTest {

    @Test
    void shouldCreateValidEvent() {

        Event event =
                new Event(
                        "Cybersecurity Executive Summit",
                        LocalDate.of(2026, 7, 2),
                        "Sao Paulo"
                );

        assertEquals(
                "Cybersecurity Executive Summit",
                event.getName()
        );

        assertEquals(
                LocalDate.of(2026, 7, 2),
                event.getDate()
        );

        assertEquals(
                "Sao Paulo",
                event.getLocation()
        );
    }
}
