package com.abdo.inscription;

import com.abdo.inscription.Feign.EvenementFeign;
import com.abdo.inscription.repos.InscriptionRespository;
import com.abdo.inscription.entities.Inscription;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
@EnableFeignClients
public class InscriptionApplication {

    public static void main(String[] args) {
        SpringApplication.run(InscriptionApplication.class, args);
    }
    @Bean
    CommandLineRunner init(InscriptionRespository inscriptionRespository , EvenementFeign evenementFeign) {
        return args -> {
            // You can add initialization code here if needed
                evenementFeign.getEvenements().forEach(e->{
                    inscriptionRespository.save(
                            Inscription.builder()
                                    .id_evenement(e.getId_evenement())
                                    .nom_participant("Participant "+(int) (1000*Math.random()))
                                    .email_participant("participant"+(int) (1000*Math.random())+"@gmail.com")
                                    .date_inscription(LocalDate.of(2024, 6, 1))
                                    .build()
                    );
                });
        };
    }

}
