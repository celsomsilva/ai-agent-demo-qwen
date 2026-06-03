package com.celso.agentdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * MessageTest
 *
 * Unit tests for the Message class.
 */
class MessageTest {

    @Test
    void shouldCreateValidMessage() {

        Message message =
                new Message(
                        "user",
                        "Hello"
                );

        assertEquals(
                "user",
                message.role()
        );

        assertEquals(
                "Hello",
                message.content()
        );
    }

    @Test
    void shouldRejectNullRole() {

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> new Message(
                                null,
                                "Hello"
                        )
                );

        assertTrue(
                exception.getMessage()
                        .contains("role")
        );
    }

    @Test
    void shouldRejectBlankRole() {

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> new Message(
                                " ",
                                "Hello"
                        )
                );

        assertTrue(
                exception.getMessage()
                        .contains("role")
        );
    }

    @Test
    void shouldRejectNullContent() {

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> new Message(
                                "user",
                                null
                        )
                );

        assertTrue(
                exception.getMessage()
                        .contains("content")
        );
    }

    @Test
    void shouldRejectBlankContent() {

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> new Message(
                                "user",
                                " "
                        )
                );

        assertTrue(
                exception.getMessage()
                        .contains("content")
        );
    }

    @Test
    void shouldTrimRoleAndContent() {

        Message message =
                new Message(
                        " user ",
                        " hello world "
                );

        assertEquals(
                "user",
                message.role()
        );

        assertEquals(
                "hello world",
                message.content()
        );
    }
}
