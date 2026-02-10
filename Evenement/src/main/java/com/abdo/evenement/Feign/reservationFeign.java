package com.abdo.evenement.Feign;

import com.abdo.evenement.model.Reservation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RESERVATION")
public interface reservationFeign {
    @GetMapping("/reservations")
    List<Reservation> getReservations();
    @GetMapping("/reservations/{id}")
    Reservation getReservationById(@PathVariable("id") Long id);
}
