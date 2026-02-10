package com.abdo.inscription.web;

import com.abdo.inscription.Feign.EvenementFeign;
import com.abdo.inscription.repos.InscriptionRespository;
import com.abdo.inscription.entities.Inscription;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class InscriptionController {
    InscriptionRespository inscriptionRespository;
    EvenementFeign evenementFeign;
    InscriptionController(InscriptionRespository inscriptionRespository, EvenementFeign evenementFeign) {
        this.inscriptionRespository = inscriptionRespository;
        this.evenementFeign = evenementFeign;
    }
    @GetMapping("/inscriptions")
    List<Inscription> getInscriptions() {
        List<Inscription> inscriptions= inscriptionRespository.findAll() ;
        inscriptions.forEach(i-> {
            i.setEvenement(evenementFeign.getEvenementById(i.getId_evenement()));
        });
        return inscriptions;
    }
    @GetMapping("/inscriptions/{id}")
    Inscription getInscriptionById(Long id) {
        Inscription i= inscriptionRespository.findById(id).orElse(null);
        if(i!=null) {
            i.setEvenement(evenementFeign.getEvenementById(i.getId_evenement()));
        }
        return i;
    }

}
