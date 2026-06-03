package com.celso.agentdemo;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;


/**
 * MeetingTest
 *
 * Unit tests for the Meeting class.
 *
 * These tests verify:
 * - successful object creation
 * - meeting scheduling representation
 * - correct field initialization
 */

class MeetingTest {

    @Test
    void shouldCreateValidMeeting() {

        LocalDateTime dateTime =
                LocalDateTime.now();

        Meeting meeting =
                new Meeting(
                        1,
                        dateTime,
                        "SCHEDULED"
                );

        assertEquals(
                1,
                meeting.getLeadId()
        );

        assertEquals(
                dateTime,
                meeting.getDateTime()
        );

        assertEquals(
                "SCHEDULED",
                meeting.getStatus()
        );
    }
}
