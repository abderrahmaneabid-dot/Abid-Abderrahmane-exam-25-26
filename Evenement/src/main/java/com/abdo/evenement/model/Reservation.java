package com.abdo.evenement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Reservation {
    private Long id_reservation;
    private String nom;
    private String adress;
    private int capacity;
}
