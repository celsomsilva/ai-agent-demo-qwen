package com.celso.agentdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * LeadQualificationTest
 *
 * Unit tests for the LeadQualification enum.
 *
 * These tests verify:
 * - enum constants existence
 * - enum lookup behavior
 */
class LeadQualificationTest {

    /**
     * Verifies that HOT qualification exists.
     */
    @Test
    void shouldContainHotQualification() {

        assertEquals(
                LeadQualification.HOT,
                LeadQualification.valueOf("HOT")
        );
    }

    /**
     * Verifies that WARM qualification exists.
     */
    @Test
    void shouldContainWarmQualification() {

        assertEquals(
                LeadQualification.WARM,
                LeadQualification.valueOf("WARM")
        );
    }

    /**
     * Verifies that COLD qualification exists.
     */
    @Test
    void shouldContainColdQualification() {

        assertEquals(
                LeadQualification.COLD,
                LeadQualification.valueOf("COLD")
        );
    }
}
