package com.celso.agentdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * LeadStatusTest
 *
 * Unit tests for the LeadStatus enum.
 *
 * These tests verify:
 * - enum constants existence
 * - enum lookup behavior
 */
class LeadStatusTest {

    /**
     * Verifies that CAPTURED status exists.
     */
    @Test
    void shouldContainCapturedStatus() {

        assertEquals(
                LeadStatus.CAPTURED,
                LeadStatus.valueOf("CAPTURED")
        );
    }

    /**
     * Verifies that INVITED status exists.
     */
    @Test
    void shouldContainInvitedStatus() {

        assertEquals(
                LeadStatus.INVITED,
                LeadStatus.valueOf("INVITED")
        );
    }

    /**
     * Verifies that ATTENDED status exists.
     */
    @Test
    void shouldContainAttendedStatus() {

        assertEquals(
                LeadStatus.ATTENDED,
                LeadStatus.valueOf("ATTENDED")
        );
    }

    /**
     * Verifies that MEETING_SCHEDULED status exists.
     */
    @Test
    void shouldContainMeetingScheduledStatus() {

        assertEquals(
                LeadStatus.MEETING_SCHEDULED,
                LeadStatus.valueOf("MEETING_SCHEDULED")
        );
    }
}
