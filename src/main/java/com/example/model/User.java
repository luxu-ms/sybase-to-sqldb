package com.example.model;

public class User {
    private int id;
    private String username;
    private String email;
    private String createdDate;
    
    public User() {
    }
    
    public User(int id, String username, String email, String createdDate) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.createdDate = createdDate;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
}
