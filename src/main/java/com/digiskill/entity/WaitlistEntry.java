package com.digiskill.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "waitlist_entry")
public class WaitlistEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private LocalDateTime timestamp;

    // Constructors
    public WaitlistEntry() {}

    public WaitlistEntry(String name, String email, LocalDateTime timestamp) {
        this.name = name;
        this.email = email;
        this.timestamp = timestamp;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "WaitlistEntry [id=" + id + ", name=" + name + ", email=" + email + ", timestamp=" + timestamp + "]";
    }
}
