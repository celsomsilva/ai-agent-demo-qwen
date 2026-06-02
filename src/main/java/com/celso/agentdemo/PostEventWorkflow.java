package com.celso.agentdemo;

import java.time.LocalDateTime;

/**
 * PostEventWorkflow
 *
 * Simulates the post-event commercial follow-up
 * sequence used to convert engaged leads into
 * scheduled sales meetings.
 */
public class PostEventWorkflow {

    public void execute(
            DatabaseManager db,
            long leadId
    ) {

        db.saveInteraction(
                new Interaction(
                        leadId,
                        "THANK_YOU",
                        "Thank-you message sent after event attendance.",
                        LocalDateTime.now()
                )
        );

        db.saveInteraction(
                new Interaction(
                        leadId,
                        "FOLLOW_UP",
                        "Personalized follow-up sent based on event interest.",
                        LocalDateTime.now()
                )
        );

        db.saveInteraction(
                new Interaction(
                        leadId,
                        "MEETING_INVITATION",
                        "Invitation sent to schedule a product demonstration.",
                        LocalDateTime.now()
                )
        );
    }
}
