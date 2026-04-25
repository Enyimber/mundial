package com.mundial.app.Controlador;

import com.mundial.app.Entidades.Jugador;
import com.mundial.app.Repositorio.ClubRepositorio;
import com.mundial.app.Repositorio.JugadorRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// ---- REST API ----
@RestController
@RequestMapping("/api/jugadores")
class JugadorRestControlador {

    @Autowired JugadorRepositorio repo;

    @GetMapping
    public List<Jugador> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Jugador> buscar(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/club/{clubId}")
    public List<Jugador> porClub(@PathVariable String clubId) {
        return repo.findByClubId(clubId);
    }

    @PostMapping
    public Jugador crear(@RequestBody Jugador jugador) { return repo.save(jugador); }

    @PutMapping("/{id}")
    public ResponseEntity<Jugador> actualizar(@PathVariable String id, @RequestBody Jugador jugador) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        jugador.setId(id);
        return ResponseEntity.ok(repo.save(jugador));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

// ---- Web (Thymeleaf) ----
@Controller
@RequestMapping("/jugadores")
class JugadorWebControlador {

    @Autowired JugadorRepositorio repo;
    @Autowired ClubRepositorio clubRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("jugadores", repo.findAll());
        return "verJugador";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("jugador", new Jugador());
        model.addAttribute("clubs", clubRepo.findAll());
        return "formJugador";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Jugador jugador) {
        repo.save(jugador);
        return "redirect:/jugadores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        Optional<Jugador> jugador = repo.findById(id);
        if (jugador.isEmpty()) return "redirect:/jugadores";
        model.addAttribute("jugador", jugador.get());
        model.addAttribute("clubs", clubRepo.findAll());
        return "formJugador";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/jugadores";
    }
}
