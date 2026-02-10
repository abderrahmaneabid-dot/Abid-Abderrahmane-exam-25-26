package com.abdo.evenement.entities;

import com.abdo.evenement.model.Reservation;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Evenement {
    @Id
    @GeneratedValue
    private Long id_evenement;
    private Long id_reservation;
    private String nom;
    private LocalDate date;
    private int prix;
    @Transient
    private Reservation reservation;
}
