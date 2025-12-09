package com.gaurav.bookmyshow.models;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Ticket extends BaseModel {
    private int amount;
    private Date timeOfBooking;
    @ManyToOne
    private Show show;
    @ManyToMany
    private List<Seat> seats;
    @ManyToOne
    private User bookedBy;
    @OneToMany(mappedBy = "ticket")
    private List<Payment> payments;
    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    public int getAmount() {
        return this.amount;
    }

    public Date getTimeOfBooking() {
        return this.timeOfBooking;
    }

    public Show getShow() {
        return this.show;
    }

    public List<Seat> getSeats() {
        return this.seats;
    }

    public User getBookedBy() {
        return this.bookedBy;
    }

    public List<Payment> getPayments() {
        return this.payments;
    }

    public TicketStatus getStatus() {
        return this.status;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setTimeOfBooking(Date timeOfBooking) {
        this.timeOfBooking = timeOfBooking;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    public void setBookedBy(User bookedBy) {
        this.bookedBy = bookedBy;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }
}
