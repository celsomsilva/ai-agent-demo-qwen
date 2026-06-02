package com.celso.agentdemo;

import java.time.LocalDate;

/**
 * Event
 *
 * Represents a business event used for
 * lead engagement and qualification.
 *
 * Events serve as the central point of
 * interaction between prospects and the
 * sales process.
 *
 * Leads are invited to attend the event,
 * receive reminders before it occurs,
 * and enter follow-up workflows after
 * participation.
 */
public class Event {

    private final String name;

    private final LocalDate date;

    private final String location;

    public Event(
            String name,
            LocalDate date,
            String location
    ) {

        this.name = name;
        this.date = date;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }
}
