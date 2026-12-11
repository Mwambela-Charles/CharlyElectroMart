
package com.electromart.model;//this is an abstract class that give the layout for user information


public abstract class User {

    private int userId;
    private String fullName;
    private String email;
    private String password;
    private String phoneNumber;

    //I've used a parameterized constructor to initialize the variables using the 'this' keyword
    public User(int userId, String fullName,
                String email, String password,
                String phoneNumber) {

        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public int getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;//will implement hash functions for security purposes
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public abstract void displayDashboard();
}
/**
 * Abstraction ->User is an abstract class
 * Encapsulation ->the fields are private
 * Inheritance -> Customer and Administrator will extend User
 * Polymorphism -> Each user will implement its own dashboard ie. displayDashboard();
 * Although the fields are private they can be extended as they are within the same  package.
 *
 */