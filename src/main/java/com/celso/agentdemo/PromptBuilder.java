package com.celso.agentdemo;

import java.util.List;
import java.util.Objects;

/**
 * PromptBuilder
 *
 * Responsible for constructing a textual prompt from a sequence
 * of structured messages.
 *
 * This class isolates prompt formatting logic from transport,
 * execution, and model-specific concerns, allowing prompt
 * construction to be tested independently.
 */
public final class PromptBuilder {

    /**
     * Utility class.
     */
    private PromptBuilder() {
        throw new UnsupportedOperationException(
                "Utility class"
        );
    }

    /**
     * Builds a textual prompt from a list of messages.
     *
     * @param messages conversation messages
     * @return formatted prompt
     */
	public static String build(List<Message> messages) {

	    StringBuilder sb = new StringBuilder();

	    for (Message message : messages) {

		sb.append(message.content())
		  .append("\n\n");
	    }

	    return sb.toString();
	}

    /**
     * Capitalizes the first character of a string.
     */
    private static String cap(
            String value
    ) {

        if (value == null || value.isBlank()) {
            return "Unknown";
        }

        return value.substring(0, 1)
                .toUpperCase()
                + value.substring(1);
    }
}
