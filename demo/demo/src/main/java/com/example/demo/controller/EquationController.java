package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Resultat;
import com.example.demo.service.EquationService;

@Controller
public class EquationController {

    private final EquationService service;

    public EquationController(EquationService service) {
        this.service = service;
    }

    @GetMapping("/equation")
    public String calculEquation(
        @RequestParam(required = false, defaultValue = "0") double a,
        @RequestParam(required = false, defaultValue = "0") double b,
        @RequestParam(required = false, defaultValue = "0") double c,
        Model model
    ) {
        // Calcul uniquement si a != 0 pour éviter division par 0
        if(a != 0) {
            Resultat resultat = service.resoudre(a, b, c);
            model.addAttribute("resultat", resultat);
        }
        return "equation";
    }

}
