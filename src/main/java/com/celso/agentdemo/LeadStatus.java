package com.celso.agentdemo;

/**
 * LeadStatus
 *
 * Represents the current stage of a lead
 * within the event engagement and sales funnel.
 *
 * The status is updated as the lead progresses
 * through qualification, event participation,
 * follow-up, and commercial conversion.
 *
 * CAPTURED:
 * Lead registration completed.
 *
 * ENRICHED:
 * Lead profile enriched with additional information.
 *
 * QUALIFIED:
 * Lead evaluated and considered relevant for the event.
 *
 * INVITED:
 * Invitation sent to the lead.
 *
 * CONFIRMED:
 * Lead confirmed attendance.
 *
 * ATTENDED:
 * Lead attended the event.
 *
 * FOLLOW_UP:
 * Lead is currently in the post-event engagement process.
 *
 * MEETING_SCHEDULED:
 * Commercial meeting successfully scheduled.
 *
 * LOST:
 * Lead disengaged or was disqualified.
 */
public enum LeadStatus {

    CAPTURED,

    ENRICHED,

    QUALIFIED,

    INVITED,

    CONFIRMED,

    ATTENDED,

    FOLLOW_UP,

    MEETING_SCHEDULED,

    LOST
}
