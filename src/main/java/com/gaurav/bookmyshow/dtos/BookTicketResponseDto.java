package com.gaurav.bookmyshow.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class BookTicketResponseDto {
    private int amount;
    private Long ticketId;
    private List<String> seatNumbers;
    private String auditoriumName;
    private ResponseStatus responseStatus;

}
