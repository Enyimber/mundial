package com.mundial.app.Controlador;

import com.mundial.app.Repositorio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeControlador {

    @Autowired ClubRepositorio clubRepo;
    @Autowired JugadorRepositorio jugadorRepo;
    @Autowired CompeticionRepositorio competicionRepo;
    @Autowired EntrenadorRepositorio entrenadorRepo;
    @Autowired AsociacionRepositorio asociacionRepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalClubes", clubRepo.count());
        model.addAttribute("totalJugadores", jugadorRepo.count());
        model.addAttribute("totalCompeticiones", competicionRepo.count());
        model.addAttribute("totalEntrenadores", entrenadorRepo.count());
        model.addAttribute("competiciones", competicionRepo.findAll());
        return "index";
    }
}
