package com.gaurav.bookmyshow.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
public class BookTicketRequestDto {
    private List<Long> seatIds;
    private Long userId;
    private Long showId;


}
