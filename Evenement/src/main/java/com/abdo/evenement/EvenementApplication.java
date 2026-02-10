package com.abdo.evenement;

import com.abdo.evenement.Feign.reservationFeign;
import com.abdo.evenement.entities.Evenement;
import com.abdo.evenement.model.Reservation;
import com.abdo.evenement.repos.EvenementRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class EvenementApplication {

    public static void main(String[] args) {
        SpringApplication.run(EvenementApplication.class, args);
    }
    @Bean
    CommandLineRunner init(EvenementRepository env, reservationFeign reservationFeign) {
        return args -> {
            List<Reservation> reservations= reservationFeign.getReservations();
            reservations.forEach(r-> {
                Evenement e=Evenement.builder()
                        .nom("Evenement "+(int) (1000*Math.random()))
                        .id_reservation(r.getId_reservation())
                        .date(LocalDate.of(2024, 6, 1))
                        .prix((int) (1000*Math.random()))
                        .build();
                env.save(e);

            });
        };


    }
    }



