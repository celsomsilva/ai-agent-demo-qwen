package com.celso.agentdemo;

import java.time.LocalDateTime;


/**
 * Interaction
 *
 * Represents a communication event between
 * the system and a lead.
 *
 * Interactions are persisted to provide
 * engagement history and workflow tracking.
 */
public class Interaction {

    private final long leadId;

    private final String type;

    private final String message;

    private final LocalDateTime timestamp;

    public Interaction(
            long leadId,
            String type,
            String message,
            LocalDateTime timestamp
    ) {

        this.leadId = leadId;
        this.type = type;
        this.message = message;
        this.timestamp = timestamp;
    }

    public long getLeadId() {
        return leadId;
    }

    public String getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
  
  
}
