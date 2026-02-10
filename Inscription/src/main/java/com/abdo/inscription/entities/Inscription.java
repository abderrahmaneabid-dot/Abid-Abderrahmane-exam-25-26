package com.abdo.inscription.entities;

import com.abdo.inscription.model.Evenement;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Inscription {
    @Id
    @GeneratedValue
    private Long id_inscription;
    private Long id_evenement;
    private String nom_participant;
    private String email_participant;
    private LocalDate date_inscription;

    @Transient
    private Evenement evenement;
}
