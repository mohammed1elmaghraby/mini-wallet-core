package com.elmaghraby.wallet.model;

/**
 * An immutable wallet owner, identified by an id, a name and a phone number.
 * All three fields are required and validated on construction.
 */
public class User {
    private final String id;
    private final String name;
    private final String phoneNumber;

    /**
     * Creates a user, rejecting any missing or blank field.
     *
     * @param id          unique user id; must not be null or blank
     * @param name        the user's name; must not be null or blank
     * @param phoneNumber the user's phone number; must not be null or blank
     *                    (the format is not checked)
     * @throws IllegalArgumentException if any argument is null or blank
     */
    public User(String id, String name, String phoneNumber) {
        if(id == null || id.isBlank()) {
            throw new IllegalArgumentException("User id cannot be blank or null.");
        }

        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("User name cannot be blank or null.");
        }

        if(phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("User phone number cannot be blank or null.");
        }

        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    /** @return the unique user id */
    public String getId() {
        return id;
    }

    /** @return the user's name */
    public String getName() {
        return name;
    }

    /** @return the user's phone number */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "User{id= "+id+", name= "+name+", phone number= "+phoneNumber+"}";
    }
}
