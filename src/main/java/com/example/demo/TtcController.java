package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TtcController {

    @GetMapping("/calculTTC")
    public String calculTTC(@RequestParam(required = false) Double montantHT) {
        // Vérifier si le paramètre montantHT est présent et valide
        if (montantHT == null || montantHT < 0) {
            return "Erreur : Veuillez fournir un montant HT valide (positif et non nul).";
        }

        // Calcul TTC avec une taxe de 5%
        double ttc = montantHT * 1.05;
        return "Montant TTC : " + ttc;
    }
}
