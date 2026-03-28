package com.airtribe.learntrack.entity;

// Trainer extends Person to show inheritance and method overriding
public class Trainer extends Person {
    private String title; // e.g., "Dr.", "Mr.", "Senior Instructor"

    public Trainer(String id, String firstName, String lastName, String email, String title) {
        super(id, firstName, lastName, email); // use of super in constructor
        this.title = title;
    }

    // convenience constructor without email
    public Trainer(String id, String firstName, String lastName, String title) {
        super(id, firstName, lastName); // calls Person(id, firstName, lastName)
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Override getDisplayName to include the trainer's title
    @Override
    public String getDisplayName() {
        if (title == null || title.isEmpty()) {
            return super.getDisplayName();
        }
        return title + " " + super.getDisplayName();
    }
}

