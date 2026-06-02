package com.celso.agentdemo;

import java.time.LocalDateTime;

/**
 * PreEventWorkflow
 *
 * Simulates the pre-event engagement sequence
 * used to increase attendance and reduce
 * no-show rates.
 */
public class PreEventWorkflow {

    public void execute(
            DatabaseManager db,
            long leadId
    ) {

        db.saveInteraction(
                new Interaction(
                        leadId,
                        "INVITATION",
                        "Invitation sent to cybersecurity event.",
                        LocalDateTime.now()
                )
        );

        db.saveInteraction(
                new Interaction(
                        leadId,
                        "REMINDER_7_DAYS",
                        "Event starts in one week.",
                        LocalDateTime.now()
                )
        );

        db.saveInteraction(
                new Interaction(
                        leadId,
                        "REMINDER_1_DAY",
                        "Event starts tomorrow.",
                        LocalDateTime.now()
                )
        );
    }
}
