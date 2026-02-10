package com.abdo.inscription.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Evenement {
    private Long id_evenement;
    private Long id_reservation;
    private String nom;
    private LocalDate date;
    private int prix;
}
