package com.celso.agentdemo;

/**
 * Message
 *
 * Immutable value object representing a message exchanged
 * with a Large Language Model (LLM).
 *
 * This abstraction is intentionally minimal and provider-agnostic,
 * allowing the application to remain decoupled from any specific
 * LLM API or SDK.
 *
 * Typical roles include:
 * - system
 * - user
 * - assistant
 *
 * Validation is performed during construction to ensure
 * that all messages contain valid data.
 */
public class Message {

    private final String role;
    private final String content;

    /**
     * Creates a new message.
     *
     * @param role message role
     * @param content message content
     */
    public Message(
            String role,
            String content
    ) {

        /*
         * Basic validation to prevent invalid
         * prompts from being generated.
         */
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException(
                    "role cannot be null or blank"
            );
        }

        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException(
                    "content cannot be null or blank"
            );
        }

        this.role = role.trim();
        this.content = content.trim();
    }

    /**
     * Returns the message role.
     */
    public String role() {
        return role;
    }

    /**
     * Returns the message content.
     */
    public String content() {
        return content;
    }
}
