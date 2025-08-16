package com.userdetails.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "email_addresses")
public class EmailAddress {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    
    @Enumerated(EnumType.STRING)
    private EmailType type;
    
    private String label; // Custom label for the email
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    // Constructors
    public EmailAddress() {}
    
    public EmailAddress(String email, EmailType type, User user) {
        this.email = email;
        this.type = type;
        this.user = user;
    }
    
    public EmailAddress(String email, EmailType type, String label, User user) {
        this.email = email;
        this.type = type;
        this.label = label;
        this.user = user;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public EmailType getType() {
        return type;
    }
    
    public void setType(EmailType type) {
        this.type = type;
    }
    
    public String getLabel() {
        return label;
    }
    
    public void setLabel(String label) {
        this.label = label;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public enum EmailType {
        WORK, PERSONAL, OTHER
    }
}
