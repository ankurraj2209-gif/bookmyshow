package com.gaurav.bookmyshow.service;

import com.gaurav.bookmyshow.exception.InvalidArgumentException;
import com.gaurav.bookmyshow.exception.SeatNotAvailaibleException;
import com.gaurav.bookmyshow.models.*;
import com.gaurav.bookmyshow.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {
    private SeatRepository seatRepository;
    private ShowSeatRepository showSeatRepository;
    private ShowRepository showRepository;
    private UserRepository userRepository;
    private TicketRepository ticketRepository;
    private PriceCalculator priceCalculator;

    @Autowired
    public TicketService(SeatRepository seatRepository,
                         ShowSeatRepository showSeatRepository,
                         ShowRepository showRepository,
                         UserRepository userRepository,
                         TicketRepository ticketRepository,
                         PriceCalculator priceCalculator  ) {
        this.seatRepository = seatRepository;
        this.showSeatRepository = showSeatRepository;
        this.showRepository = showRepository;
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
        this.priceCalculator = priceCalculator;
    }

    public Ticket bookTicket(List<Long> seatIds,Long userId,Long showId) throws InvalidArgumentException, SeatNotAvailaibleException {
        List<Seat>  seats=seatRepository.findAllByIdIn(seatIds);
        Optional<Show> showOptional=showRepository.findById(showId);
        if(showOptional.isEmpty()){
         throw new InvalidArgumentException(showId+"doesn't exist");
        }
        List<ShowSeat> showSeats=showSeatRepository.findAllBySeatInAndShow(
                seats,showOptional.get());

        for(ShowSeat showSeat:showSeats){
            if(!showSeat.getStatus().equals(ShowSeatStatus.AVAILABLE)){
                throw new SeatNotAvailaibleException();
            }
        }
        List<ShowSeat> savedShowSeats=new ArrayList<ShowSeat>();
        for(ShowSeat showSeat:showSeats){
            showSeat.setStatus(ShowSeatStatus.BOOKED);
            showSeat.setLookedAt(new Date());
            savedShowSeats.add(showSeatRepository.save(showSeat));
        }
        Optional<User> userOptional=userRepository.findById(userId);
        if(userOptional.isEmpty()){
            throw new InvalidArgumentException("User with id "+userId+"doesn't exist");
        }

        Ticket ticket=new Ticket();
        ticket.setBookedBy(userOptional.get());
        ticket.setShow(showOptional.get());
        ticket.setStatus(TicketStatus.PROCESSING);
        ticket.setAmount(priceCalculator.calculatePrice(showId,savedShowSeats));
        ticket.setSeats(seats);
        ticket.setTimeOfBooking(new Date());
        Ticket savedTicket= ticketRepository.save(ticket);
        return savedTicket;
    }
}
