package com.celso.agentdemo;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;


/**
 * InteractionTest
 *
 * Unit tests for the Interaction class.
 *
 * These tests verify:
 * - successful object creation
 * - communication history representation
 * - correct field initialization
 */

class InteractionTest {

    @Test
    void shouldCreateValidInteraction() {

        LocalDateTime timestamp =
                LocalDateTime.now();

        Interaction interaction =
                new Interaction(
                        1,
                        "INVITATION",
                        "Invitation sent.",
                        timestamp
                );

        assertEquals(
                1,
                interaction.getLeadId()
        );

        assertEquals(
                "INVITATION",
                interaction.getType()
        );

        assertEquals(
                "Invitation sent.",
                interaction.getMessage()
        );

        assertEquals(
                timestamp,
                interaction.getTimestamp()
        );
    }
}
