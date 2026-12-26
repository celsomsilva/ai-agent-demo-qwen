package com.celso.agentdemo;

import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * AgentDemo
 *
 * Demonstrates an AI-assisted event engagement
 * workflow for lead qualification and conversion.
 *
 * The workflow consists of:
 *
 * 1. Event creation
 * 2. Lead capture
 * 3. Lead qualification
 * 4. SQLite persistence
 * 5. Pre-event engagement workflow
 * 6. Post-event engagement workflow
 * 7. Meeting scheduling
 * 8. Lead enrichment using an LLM
 * 9. Personalized message generation
 * 10. Follow-up recommendation
 *
 * The purpose of this example is educational and
 * illustrates how business rules, workflow
 * automation, persistence, and Large Language
 * Models can be combined inside a Java application.
 */
public class AgentDemo {

    /*
     * Scoring constants.
     *
     * Using named constants avoids magic numbers
     * and makes future adjustments easier.
     */
    private static final int EXECUTIVE_SCORE = 40;
    private static final int MANAGER_SCORE = 25;
    private static final int DEFAULT_ROLE_SCORE = 10;

    private static final int LARGE_COMPANY_SCORE = 25;
    private static final int MEDIUM_COMPANY_SCORE = 20;
    private static final int SMALL_COMPANY_SCORE = 5;

    private static final int HOT_THRESHOLD = 60;
    private static final int WARM_THRESHOLD = 35;

    public static void main(String[] args) {
    
        DatabaseManager db = new DatabaseManager();


        db.initializeDatabase();

        System.out.println("Database initialized.");
        
                
        // Uncomment for clean demo executions
	 db.clearAllData();

        try {

            Lead lead = new Lead(
                    "Carlos Silva",
                    "CTO",
                    "Example Healthcare",
                    800
            );

            LeadQualification qualification = classifyLead(lead);
            
            long leadId = db.saveLead(
		lead,
		qualification,
		LeadStatus.CAPTURED
	    );
	    
	    
   	    System.out.println("Lead persisted successfully.");
	    
	    db.printAllLeads();	    
	    
	    PreEventWorkflow workflow =  new PreEventWorkflow();
	    workflow.execute(db, leadId);
	    
	    
	    PostEventWorkflow postEventWorkflow = new PostEventWorkflow();
	    postEventWorkflow.execute(db, leadId);	    
	    
	    db.printAllInteractions();
	    
	    
	    db.saveMeeting(
	        new Meeting(leadId,
                    LocalDateTime.now()
                        .plusDays(3),
                    "SCHEDULED"
                )
	    );

	    db.printAllMeetings();
	    
	    
	    
	    Event event = new Event(
                "Cybersecurity Executive Summit",
                LocalDate.now().plusDays(30),
                "Sao Paulo"
            );	    
            


            LLM llm = new LLM();

            String enrichment = enrichLead(llm, lead);

            String message =
                    generateMessage(
                            llm,
                            lead,
                            enrichment,
                            qualification
                    );

            String action =
                    recommendAction(qualification);

            printReport(
            	    event,
                    lead,
                    qualification,
                    enrichment,
                    message,
                    action
            );

        } catch (Exception e) {

            System.err.println(
                    "Application error: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    /**
     * Applies a simple rule-based scoring strategy
     * to determine the lead classification.
     *
     * @param lead lead to evaluate
     * @return lead qualification
     */
    private static LeadQualification classifyLead(
            Lead lead
    ) {

        int score = 0;

        String role =
                lead.getRole()
                        .toLowerCase()
                        .trim();

        /*
         * Role-based scoring.
         */
        if (role.contains("ciso")
                || role.contains("cto")) {

            score += EXECUTIVE_SCORE;

        } else if (role.contains("director")
                || role.contains("manager")) {

            score += MANAGER_SCORE;

        } else {

            score += DEFAULT_ROLE_SCORE;
        }

        /*
         * Company-size scoring.
         */
        if (lead.getCompanySize() >= 1000) {

            score += LARGE_COMPANY_SCORE;

        } else if (lead.getCompanySize() >= 200) {

            score += MEDIUM_COMPANY_SCORE;

        } else {

            score += SMALL_COMPANY_SCORE;
        }

        if (score >= HOT_THRESHOLD) {
            return LeadQualification.HOT;
        }

        if (score >= WARM_THRESHOLD) {
            return LeadQualification.WARM;
        }

        return LeadQualification.COLD;
    }

    /**
     * Uses an LLM to generate additional business insights
     * about a lead profile.
     *
     * @param llm language model interface
     * @param lead lead to analyze
     * @return enriched lead profile
     */
    private static String enrichLead(
            LLM llm,
            Lead lead
    ) {

        try {

            List<Message> messages =
                    List.of(

                            new Message(
                                    "system",
                                    """
					You are a B2B marketing assistant.

					Always follow the requested output format.

					Keep answers extremely short.

					Use bullet points only.

					Never write paragraphs.

					Never add explanations unless explicitly requested.
                                    """
                            ),

                            new Message(
					"user",
					"""
					Analyze this lead.

					Name: %s
					Role: %s
					Company: %s
					Company Size: %d

					Return exactly this format:

					Priorities:
					- item 1
					- item 2

					Interests:
					- item 1
					- item 2

					Communication Angle:
					- item 1

					Rules:
					- Maximum 2 items per section
					- Maximum 10 words per item
					- Do not write paragraphs
					- Do not explain
					- Do not repeat the lead information
					- Do not add extra sections
					- Stop after Communication Angle
					"""
						.formatted(
							lead.getName(),
							lead.getRole(),
							lead.getCompany(),
							lead.getCompanySize()
						)
				)
                    );

            return llm.generateResponse(messages);

        } catch (Exception e) {

            return """
                   Unable to enrich lead profile.
                   Please verify the LLM configuration.
                   """;
        }
    }

    /**
     * Generates a personalized communication message
     * using the enriched lead profile.
     *
     * @param llm language model interface
     * @param lead target lead
     * @param enrichment enriched lead information
     * @param qualification lead classification
     * @return personalized communication
     */
    private static String generateMessage(
            LLM llm,
            Lead lead,
            String enrichment,
            LeadQualification qualification
    ) {

        try {

            List<Message> messages =
                    List.of(

                            new Message(
                                    "system",
                                    """
                                    You write short professional B2B event messages.
                                    """
                            ),

                            new Message(
                                    "user",
                                    """
                                    Write a short personalized event invitation.

                                    Lead:
                                    Name: %s
                                    Role: %s
                                    Company: %s
                                    Company Size: %d

                                    Lead Classification:
                                    %s

                                    Enriched Profile:
                                    %s

                                    Requirements:
                                    - Maximum 3 sentences
                                    - No signatures
                                    - No placeholders
                                    - No contact information
                                    - Return only the message body
                                    """
                                            .formatted(
                                                    lead.getName(),
                                                    lead.getRole(),
                                                    lead.getCompany(),
                                                    lead.getCompanySize(),
                                                    qualification,
                                                    enrichment
                                            )
                            )
                    );

            return llm.generateResponse(messages);

        } catch (Exception e) {

            return """
                   Unable to generate message.
                   Please verify the LLM configuration.
                   """;
        }
    }

    /**
     * Suggests the next commercial action
     * based on lead classification.
     */
    private static String recommendAction(
            LeadQualification qualification
    ) {

        return switch (qualification) {

            case HOT ->
                    "Schedule a product demonstration.";

            case WARM ->
                    "Send personalized content and request a discovery call.";

            case COLD ->
                    "Add to nurturing workflow.";
        };
    }

    /**
     * Prints the workflow results in a structured format.
     */
    private static void printReport(
    	    Event event,
            Lead lead,
            LeadQualification qualification,
            String enrichment,
            String message,
            String action
    ) {
    
	System.out.println();
	System.out.println(
		"================================================"
	);

	System.out.println(
		"EVENT"
	);

	System.out.println(
		"================================================"
	);

	System.out.println(
		"Name: " + event.getName()
	);

	System.out.println(
		"Date: " + event.getDate()
	);

	System.out.println(
		"Location: " + event.getLocation()
	);

        section("LEAD PROFILE");

        System.out.println("Name: " + lead.getName());
        System.out.println("Role: " + lead.getRole());
        System.out.println("Company: " + lead.getCompany());
        System.out.println("Company Size: " + lead.getCompanySize());

        section("LEAD CLASSIFICATION");

        System.out.println(qualification);

        section("ENRICHED PROFILE");

        System.out.println(enrichment);

        section("PERSONALIZED MESSAGE");

        System.out.println(message);

        section("RECOMMENDED ACTION");

        System.out.println(action);
    }

    /**
     * Prints a report section title.
     */
    private static void section(String title) {

        System.out.println();
        System.out.println(
                "================================================"
        );

        System.out.println(title);

        System.out.println(
                "================================================"
        );
    }
}
