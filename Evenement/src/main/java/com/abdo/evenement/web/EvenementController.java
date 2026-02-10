package com.abdo.evenement.web;

import com.abdo.evenement.Feign.reservationFeign;
import com.abdo.evenement.entities.Evenement;
import com.abdo.evenement.model.Reservation;
import com.abdo.evenement.repos.EvenementRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EvenementController {
    EvenementRepository evenementRepository;
    reservationFeign reservationFeign;
    EvenementController(EvenementRepository evenementRepository, reservationFeign reservationFeign) {
        this.evenementRepository = evenementRepository;
        this.reservationFeign = reservationFeign;
    }
    @GetMapping("/evenements")
    List<Evenement> getEvenements(){
        List<Evenement> evenements= evenementRepository.findAll() ;
        evenements.forEach(e-> {
            e.setReservation(reservationFeign.getReservationById(e.getId_reservation()));
        });
        return evenements;
    }
        @GetMapping("/evenements/{id}")
        Evenement getEvenementById(@PathVariable Long id){
            Evenement e=evenementRepository.findById(id).orElse(null);
            if(e!=null) {
                e.setReservation(reservationFeign.getReservationById(e.getId_reservation()));
            }
            return e;
        }
}
