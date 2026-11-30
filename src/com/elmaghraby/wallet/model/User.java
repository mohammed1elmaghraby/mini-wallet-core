package com.elmaghraby.wallet.model;

public class User {
    private final String id;
    private final String name;
    private final String phoneNumber;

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

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "User{id= "+id+", name= "+name+", phone number= "+phoneNumber+"}";
    }
}
