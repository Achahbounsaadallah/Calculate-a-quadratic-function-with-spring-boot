package com.example.demo.service;
import org.springframework.stereotype.Service;

import com.example.demo.model.Resultat;
@Service
public class EquationService {

    public Resultat resoudre(double a, double b, double c) {
        Resultat resultat = new Resultat();
        double delta = b*b - 4*a*c;

        if (delta > 0) {
            resultat.setX1((-b + Math.sqrt(delta)) / (2*a));
            resultat.setX2((-b - Math.sqrt(delta)) / (2*a));
            resultat.setMessage("Deux solutions réelles distinctes");

        } else if (delta == 0) {
            resultat.setX1(-b / (2*a));
            resultat.setMessage("Une seule solution réelle");

        } else {
            // 🔹 Cas des solutions complexes
            double partieReelle = -b / (2*a);
            double partieImaginaire = Math.sqrt(-delta) / (2*a);

            resultat.setX1Complexe(
                partieReelle + " + i" + partieImaginaire
            );
            resultat.setX2Complexe(
                partieReelle + " - i" + partieImaginaire
            );
            resultat.setMessage("Deux solutions complexes");
        }

        return resultat;
    }
}
