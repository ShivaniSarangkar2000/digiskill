package com.digiskill.entity;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "workshop")
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private LocalDate startDate;
    private int totalSeats;
    private int seatsLeft;
    private double earlyBirdPrice;
    private double standardPrice;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getSeatsLeft() { return seatsLeft; }
    public void setSeatsLeft(int seatsLeft) { this.seatsLeft = seatsLeft; }

    public double getEarlyBirdPrice() { return earlyBirdPrice; }
    public void setEarlyBirdPrice(double earlyBirdPrice) { this.earlyBirdPrice = earlyBirdPrice; }

    public double getStandardPrice() { return standardPrice; }
    public void setStandardPrice(double standardPrice) { this.standardPrice = standardPrice; }

    @Override
    public String toString() {
        return "Workshop [id=" + id + ", name=" + name + ", startDate=" + startDate +
                ", totalSeats=" + totalSeats + ", seatsLeft=" + seatsLeft +
                ", earlyBirdPrice=" + earlyBirdPrice + ", standardPrice=" + standardPrice + "]";
    }
}
