package com.celso.agentdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * LeadTest
 *
 * Unit tests for the Lead class.
 *
 * These tests verify:
 * - successful object creation
 * - constructor validation
 * - handling of invalid input data
 */
class LeadTest {

    /**
     * Verifies that a valid lead can be created.
     */
    @Test
    void shouldCreateValidLead() {

        Lead lead = new Lead(
                "Carlos Silva",
                "CTO",
                "Example Healthcare",
                800
        );

        assertEquals("Carlos Silva", lead.getName());
        assertEquals("CTO", lead.getRole());
        assertEquals("Example Healthcare", lead.getCompany());
        assertEquals(800, lead.getCompanySize());
    }

    /**
     * Verifies that null names are rejected.
     */
    @Test
    void shouldRejectNullName() {

        assertThrows(
                NullPointerException.class,
                () -> new Lead(
                        null,
                        "CTO",
                        "Example Healthcare",
                        800
                )
        );
    }

    /**
     * Verifies that blank roles are rejected.
     */
    @Test
    void shouldRejectBlankRole() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Lead(
                        "Carlos Silva",
                        " ",
                        "Example Healthcare",
                        800
                )
        );
    }

    /**
     * Verifies that negative company sizes are rejected.
     */
    @Test
    void shouldRejectNegativeCompanySize() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Lead(
                        "Carlos Silva",
                        "CTO",
                        "Example Healthcare",
                        -1
                )
        );
    }
}
