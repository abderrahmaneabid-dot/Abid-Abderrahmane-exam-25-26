package com.abdo.inscription.Feign;

import com.abdo.inscription.model.Evenement;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "EVENEMENT")
public interface EvenementFeign {
    @GetMapping("/evenements")
    List<Evenement> getEvenements();
        @GetMapping("/evenements/{id}")
        Evenement getEvenementById(@PathVariable Long id);
}
