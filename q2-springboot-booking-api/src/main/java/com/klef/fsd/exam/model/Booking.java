package com.klef.fsd.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @Column(name = "booking_id", nullable = false, updatable = false)
    private String bookingId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "booking_date")
    private LocalDate date;

    @Column(name = "status")
    private String status;

    @Column(name = "email")
    private String email;

    @Column(name = "amount")
    private double amount;

    public Booking() {
    }

    public Booking(String bookingId, String name, LocalDate date, String status, String email, double amount) {
        this.bookingId = bookingId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.email = email;
        this.amount = amount;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}

