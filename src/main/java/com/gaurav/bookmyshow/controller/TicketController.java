package com.gaurav.bookmyshow.controller;

import com.gaurav.bookmyshow.dtos.BookTicketRequestDto;
import com.gaurav.bookmyshow.dtos.BookTicketResponseDto;
import com.gaurav.bookmyshow.dtos.ResponseStatus;
import com.gaurav.bookmyshow.models.Seat;
import com.gaurav.bookmyshow.models.Ticket;
import com.gaurav.bookmyshow.service.TicketService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Controller
public class TicketController {
    private TicketService ticketService;
    @Autowired
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }
    public BookTicketResponseDto bookTicket(BookTicketRequestDto requestDto) {
        BookTicketResponseDto responseDto = new BookTicketResponseDto();
        try {
            Ticket ticket = ticketService.bookTicket(requestDto.getSeatIds(),
                    requestDto.getUserId(), requestDto.getUserId());
            responseDto.setTicketId(ticket.getId());
            responseDto.setAmount(ticket.getAmount());
            responseDto.setAuditoriumName(ticket.getShow().getAuditorium().getName());
            // List<Seat> seats = ticket.getSeats();
            List<String> seatNumber = new ArrayList<>();
            for (Seat seat : ticket.getSeats()) {
              seatNumber.add(seat.getSeatNumber());
            }
            responseDto.setSeatNumbers(seatNumber);
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);


        } catch (Exception e) {
             responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }
}
