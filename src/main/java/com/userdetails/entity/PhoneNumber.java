package com.userdetails.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "phone_numbers")
public class PhoneNumber {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[+]?[0-9\\-\\s()]+$", message = "Invalid phone number format")
    private String number;
    
    @Enumerated(EnumType.STRING)
    private PhoneType type;
    
    private String label; // Custom label for the phone number
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    // Constructors
    public PhoneNumber() {}
    
    public PhoneNumber(String number, PhoneType type, User user) {
        this.number = number;
        this.type = type;
        this.user = user;
    }
    
    public PhoneNumber(String number, PhoneType type, String label, User user) {
        this.number = number;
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
    
    public String getNumber() {
        return number;
    }
    
    public void setNumber(String number) {
        this.number = number;
    }
    
    public PhoneType getType() {
        return type;
    }
    
    public void setType(PhoneType type) {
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
    
    public enum PhoneType {
        WORK, HOME, MOBILE, OTHER
    }
}
