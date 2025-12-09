package com.gaurav.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Payment extends BaseModel {
    private String paymentId;
    private int amount;
    @Enumerated(EnumType.ORDINAL)
    private PaymentStatus paymentStatus;
    private String refId;
    private Date time;
    @Enumerated(EnumType.ORDINAL)
    private PaymentType paymentType;
    @ManyToOne
    private Ticket ticket;
}
