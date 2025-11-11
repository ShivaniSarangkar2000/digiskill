package com.digiskill.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.Instant;

@Entity
public class Registration {

    @Id
    private String id;  // e.g., DSA-<uuid>
    private String name;
    private String email;
    private Instant timestamp;

    // Getters and Setters
    public String getId() {
        return id;
    }
    public void setId(String id) {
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

    public Instant getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "Registration [id=" + id + ", name=" + name + ", email=" + email +
               ", timestamp=" + timestamp + "]";
    }
}
