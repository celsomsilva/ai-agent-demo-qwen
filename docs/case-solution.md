# Case Solution

## Executive Summary

This project proposes an AI-powered event engagement workflow designed to improve lead qualification, increase event participation, reduce no-show rates, and accelerate post-event conversion opportunities.

The solution combines workflow automation, SQLite persistence, business rules, and a locally hosted Large Language Model (LLM) to support personalized engagement throughout the event lifecycle.

The architecture was intentionally designed to remain lightweight, explainable, reproducible, and extensible while demonstrating practical AI integration in a business context.

---

# Problem Statement

Corporate events often generate large numbers of leads.

Common challenges include:

* Limited personalization
* Manual follow-up activities
* Low attendance rates
* Inconsistent post-event communication
* Delayed sales outreach
* Lack of lead prioritization

The proposed solution automates these activities while maintaining personalized communication through AI-generated insights.

---

# Proposed Architecture


Landing Page -> Lead Capture -> Lead Qualification -> SQLite Database -> Pre-Event Workflow -> Event -> Post-Event Workflow -> Meeting Scheduling -> LLM Enrichment
 -> Personalized Communication


The workflow combines traditional business automation with AI-powered personalization.

---

# Solution Components

## Lead Management

Responsible for:

* Lead capture
* Lead qualification
* Lead persistence
* Lead status tracking

---

## Workflow Automation

Responsible for:

* Event invitations
* Reminder communications
* Post-event follow-up
* Meeting invitations

---

## Persistence Layer

Responsible for:

* Lead storage
* Interaction history
* Meeting records

SQLite was selected as a lightweight persistence solution suitable for local execution and demonstrations.

---

## AI Layer

Responsible for:

* Lead enrichment
* Interest extraction
* Communication angle generation
* Personalized message creation

The AI layer operates through a locally hosted LLM exposed through an OpenAI-compatible API.

---

# Technology Stack

## Java

Used as the primary implementation language.

Reasons:

* Strong enterprise adoption
* Mature ecosystem
* Excellent maintainability
* Clear object-oriented modeling

---

## SQLite

Used for persistence.

Reasons:

* Zero-configuration setup
* Lightweight deployment
* Fast prototyping
* Easy local execution

---

## llama.cpp

Used as the local inference runtime.

Reasons:

* Local execution
* Open-source
* No API costs
* OpenAI-compatible API support

---

## Qwen2.5-1.5B-Instruct

Used as the local Large Language Model.

Reasons:

* Lightweight deployment
* Fast local inference
* Good instruction-following capabilities
* Suitable for constrained hardware

---

# Communication Strategy

The current prototype focuses on the communication workflow itself and remains channel-agnostic.

The following communication stages are implemented:

- Invitation
- Reminder (7 days before the event)
- Reminder (1 day before the event)
- Thank-you message
- Follow-up message
- Meeting invitation

In a production environment these interactions could be delivered through multiple channels such as:

- Email
- WhatsApp
- SMS
- CRM platforms
- LinkedIn Messaging
---

# Communication Journey

## Pre-Event Workflow

### T-30 Days

Initial invitation.

Goal:

* Create awareness
* Encourage registration

---

### T-7 Days

Reminder communication.

Goal:

* Increase attendance probability

---

### T-1 Day

Final reminder.

Goal:

* Reduce no-show rates

---

# Event Participation

The participant attends the event.

---

## Post-Event Workflow

### D+1

Thank-you message.

Goal:

* Reinforce engagement

---

### D+3

Personalized follow-up.

Goal:

* Continue the conversation

---

### D+7

Meeting invitation.

Goal:

* Generate business opportunities

---

# AI Personalization

The LLM enriches lead information and generates communication guidance.

Example output:


Priorities:
- Innovation
- Scalability

Interests:
- Healthcare technology
- AI integration

Communication Angle:
- Expertise
- Case studies
`

The generated information is then used to create personalized communications.

---

# LGPD Considerations

The proposed architecture follows key LGPD principles.

## Data Minimization

Only relevant business information is collected.

Examples:

* Name
* Role
* Company
* Company Size

---

## Purpose Limitation

Data is used exclusively for event engagement and follow-up activities.

---

## Retention Control

Future versions should support:

* Data retention policies
* Automatic deletion workflows
* Archival procedures

---

## User Rights

Future versions should support:

* Data access requests
* Data correction requests
* Data deletion requests

---

# Strategic Decisions

## Decision 1: Local LLM Instead of Paid APIs

Benefits:

* Lower operating costs
* Better privacy
* Full control over inference
* No dependency on external providers

---

## Decision 2: SQLite Instead of PostgreSQL

Benefits:

* Faster development
* Simpler setup
* Reduced infrastructure requirements
* Easier demonstrations

---

## Decision 3: Workflow-Oriented Architecture

Benefits:

* Clear separation of responsibilities
* Easier testing
* Easier future expansion
* Improved maintainability

---

# Scalability Opportunities

Future versions may include:

* CRM integration
* REST APIs
* Multi-event support
* Multi-lead processing
* Vector databases
* Retrieval-Augmented Generation (RAG)
* Multi-agent workflows
* Cloud deployment
* Analytics dashboards

---

# First Five Days Implementation Plan

## Day 1

Architecture design and persistence layer.

---

## Day 2

Lead capture and qualification workflow.

---

## Day 3

LLM integration and enrichment capabilities.

---

## Day 4

Pre-event communication workflow.

---

## Day 5

Post-event workflow and meeting scheduling.

---

# Bonus: Multi-Event Scalability

The architecture can be extended by:

- Adding an Event entity
- Associating Leads with Events
- Supporting event-specific workflows
- Using PostgreSQL instead of SQLite
- Moving workflows to a queue-based architecture
- Creating event-specific prompt templates

This allows multiple industry-focused events
(finance, healthcare, manufacturing and government)
to share the same agent architecture while keeping
business rules isolated.

---

# Conclusion

The proposed solution demonstrates how AI can be integrated into a business workflow to automate lead engagement while maintaining personalization, explainability, and operational simplicity.

The architecture remains lightweight, reproducible, and extensible, allowing future evolution toward enterprise-grade deployments without significant changes to the business workflow.

