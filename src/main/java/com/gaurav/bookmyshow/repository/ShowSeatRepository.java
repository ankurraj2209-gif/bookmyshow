package com.gaurav.bookmyshow.repository;

import com.gaurav.bookmyshow.models.Seat;
import com.gaurav.bookmyshow.models.Show;
import com.gaurav.bookmyshow.models.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {
    List<ShowSeat> findAllBySeatInAndShow(List<Seat>seats, Show  show );

      ShowSeat save(ShowSeat showSeat);
}
