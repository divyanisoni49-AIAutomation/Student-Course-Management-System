package com.airtribe.learntrack.entity;

public class Student extends Person {
    private int batch;
    private boolean active;

    public Student(String id, String firstName, String lastName, String email) {
        super(id, firstName, lastName, email);
        this.batch = 0;
        this.active = true;
    }

    // constructor overloading
    public Student(String id, String firstName, String lastName) {
        this(id, firstName, lastName, "Not Provided");
    }

    public Student(String firstName, String lastName) {
        super("0", "Unknown", "Unknown", "Not Provided");
        this.batch = 0;
        this.active = true;
    }

    // inherit getId/getFirstName/getLastName/getEmail from Person

    public void setId(String id) {

        super.setId(id);
    }

    public void setFirstName(String firstName) {

        super.setFirstName(firstName);
    }

    public void setLastName(String lastName) {

        super.setLastName(lastName);
    }

    public void setEmail(String email) {

        super.setEmail(email);
    }

    public int getBatch() {

        return batch;
    }

    public void setBatch(int batch) {

        this.batch = batch;
    }

    public boolean isActive() {

        return active;
    }

    public void setActive(boolean active) {

        this.active = active;
    }

    // Example of method overriding: students include their batch in the display name
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Batch " + batch + ")";
    }
}
