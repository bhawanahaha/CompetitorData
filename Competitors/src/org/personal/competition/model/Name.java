package org.personal.competition.model;

/**
 * Represents a name consisting of a first name and a last name.
 * This class provides methods to retrieve the first name, last name, and the full name.
 */
public class Name {
    
    private String firstName;
    private String lastName;

    /**
     * Constructs a Name object with the specified first and last names.
     * 
     * @param firstName The first name of the individual.
     * @param lastName The last name of the individual.
     */
    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Gets the first name of the individual.
     * 
     * @return The first name.
     */
    public String getFirstName() {  // ✅ Getter for First Name
        return firstName;
    }

    /**
     * Gets the last name of the individual.
     * 
     * @return The last name.
     */
    public String getLastName() {  // ✅ Getter for Last Name
        return lastName;
    }

    /**
     * Gets the full name of the individual, combining the first name and last name.
     * 
     * @return The full name as a single string (first name + " " + last name).
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
