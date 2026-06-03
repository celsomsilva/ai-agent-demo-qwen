package com.celso.agentdemo;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * PromptBuilderTest
 *
 * Unit tests for the PromptBuilder utility class.
 *
 * These tests verify:
 * - prompt generation
 * - null handling
 * - empty input handling
 */
class PromptBuilderTest {

    /**
     * Verifies that a prompt can be built from
     * a valid list of messages.
     */
    @Test
    void shouldBuildPrompt() {

        List<Message> messages = List.of(
                new Message(
                        "system",
                        "You are an assistant."
                ),
                new Message(
                        "user",
                        "Analyze this lead."
                )
        );

        String prompt =
                PromptBuilder.build(messages);

        assertNotNull(prompt);
        assertFalse(prompt.isBlank());
    }

    /**
     * Verifies that null message lists are rejected.
     */
    @Test
    void shouldRejectNullMessages() {

        assertThrows(
                NullPointerException.class,
                () -> PromptBuilder.build(null)
        );
    }

    /**
     * Verifies that an empty list can still
     * produce a valid prompt structure.
     */
     @Test
     void shouldHandleEmptyList() {

	    String prompt =
		    PromptBuilder.build(List.of());

	    assertNotNull(prompt);
	    assertEquals(
		    "",
		    prompt
	    );
     }
     
     
	/**
	 * Verifies that prompt generation preserves
	 * the content of all supplied messages.
	 */
	@Test
	void shouldContainMessageContent() {

	    List<Message> messages = List.of(
		    new Message(
		            "system",
		            "System instruction"
		    ),
		    new Message(
		            "user",
		            "User request"
		    )
	    );

	    String prompt =
		    PromptBuilder.build(messages);

	    assertTrue(
		    prompt.contains(
		            "System instruction"
		    )
	    );

	    assertTrue(
		    prompt.contains(
		            "User request"
		    )
	    );
	}
}
