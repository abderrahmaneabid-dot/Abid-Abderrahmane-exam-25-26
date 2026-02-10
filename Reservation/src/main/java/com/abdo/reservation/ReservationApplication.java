package com.abdo.reservation;

import com.abdo.reservation.entities.Reservation;
import com.abdo.reservation.repos.ReservationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ReservationApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReservationApplication.class, args);
    }
    @Bean
    CommandLineRunner init(ReservationRepository repo) {
        return args -> {
            // Initialization code can be added here if needed
            Reservation r1 = Reservation.builder()
                    .nom("Salle 1")
                    .adress("Building A")
                    .capacity((int) (Math.random() * 10) + 10)
                    .build();
            repo.save(r1);
            Reservation r2 = Reservation.builder()
                    .nom("Salle 2")
                    .adress("Building B")
                    .capacity((int) (Math.random() * 10) + 10)
                    .build();
            repo.save(r2);
            repo.findAll().forEach(r -> {
                System.out.println(r);
            });
        };
    }

}
