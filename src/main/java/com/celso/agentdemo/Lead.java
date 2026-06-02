package com.celso.agentdemo;

import java.util.Objects;

/**
 * Lead
 *
 * Immutable representation of a business lead.
 *
 * This class stores the minimal information required
 * for lead qualification and personalized communication.
 *
 * Validation is performed during construction to ensure
 * the application always operates on valid lead data.
 */
public class Lead {

    private final String name;
    private final String role;
    private final String company;
    private final int companySize;

    /**
     * Creates a new lead.
     *
     * @param name lead name
     * @param role lead role or position
     * @param company company name
     * @param companySize company size (number of employees)
     */
    public Lead(String name,
                String role,
                String company,
                int companySize) {

        this.name = validate(name, "name");
        this.role = validate(role, "role");
        this.company = validate(company, "company");

        if (companySize < 0) {
            throw new IllegalArgumentException(
                    "companySize cannot be negative");
        }

        this.companySize = companySize;
    }

    /**
     * Validates string fields used by the Lead class.
     */
    private String validate(String value, String field) {

        Objects.requireNonNull(
                value,
                field + " cannot be null"
        );

        if (value.isBlank()) {
            throw new IllegalArgumentException(
                    field + " cannot be blank"
            );
        }

        return value.trim();
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getCompany() {
        return company;
    }

    public int getCompanySize() {
        return companySize;
    }
}
