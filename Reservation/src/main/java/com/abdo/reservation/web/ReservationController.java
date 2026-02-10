package com.abdo.reservation.web;

import com.abdo.reservation.entities.Reservation;
import com.abdo.reservation.repos.ReservationRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ReservationController {
    ReservationRepository repo;
    public ReservationController(ReservationRepository repo) {
        this.repo = repo;
    }
    @GetMapping("/reservations")
    public List<Reservation> findAll() {
        return repo.findAll();
    }
    @GetMapping("/reservations/{id}")
    public Reservation findById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
}
