package com.abdo.inscription.repos;

import com.abdo.inscription.entities.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscriptionRespository extends JpaRepository<Inscription, Long> {
}
