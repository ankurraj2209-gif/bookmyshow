package com.gaurav.bookmyshow.service;

import com.gaurav.bookmyshow.models.Show;
import com.gaurav.bookmyshow.models.ShowSeat;
import com.gaurav.bookmyshow.models.ShowSeatType;
import com.gaurav.bookmyshow.repository.ShowSeatTypeRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class PriceCalculator {
    private ShowSeatTypeRepository showSeatTypeRepository;
    public PriceCalculator(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }
    public int calculatePrice(Long showId, List<ShowSeat> showSeats){
         int amount=0;
        List<ShowSeatType> showSeatTypes = showSeatTypeRepository.findAllById(showId);
        for(ShowSeat showSeat : showSeats){
            for(ShowSeatType showSeatType : showSeatTypes){
                if(showSeat.getSeat().getSeatType().equals(showSeatType.getSeatType())){
                    amount=amount+showSeatType.getPrice();
                }
            }
        }
        return amount;
    }
}
