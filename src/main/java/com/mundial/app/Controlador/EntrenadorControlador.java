package com.mundial.app.Controlador;

import com.mundial.app.Entidades.Entrenador;
import com.mundial.app.Repositorio.ClubRepositorio;
import com.mundial.app.Repositorio.EntrenadorRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// ---- REST API ----
@RestController
@RequestMapping("/api/entrenadores")
class EntrenadorRestControlador {

    @Autowired EntrenadorRepositorio repo;

    @GetMapping
    public List<Entrenador> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Entrenador> buscar(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Entrenador crear(@RequestBody Entrenador entrenador) { return repo.save(entrenador); }

    @PutMapping("/{id}")
    public ResponseEntity<Entrenador> actualizar(@PathVariable String id, @RequestBody Entrenador entrenador) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        entrenador.setId(id);
        return ResponseEntity.ok(repo.save(entrenador));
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
@RequestMapping("/entrenadores")
class EntrenadorWebControlador {

    @Autowired EntrenadorRepositorio repo;
    @Autowired ClubRepositorio clubRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("entrenadores", repo.findAll());
        return "verEntrenador";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        model.addAttribute("clubs", clubRepo.findAll());
        return "formEntrenador";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Entrenador entrenador) {
        repo.save(entrenador);
        return "redirect:/entrenadores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        Optional<Entrenador> e = repo.findById(id);
        if (e.isEmpty()) return "redirect:/entrenadores";
        model.addAttribute("entrenador", e.get());
        model.addAttribute("clubs", clubRepo.findAll());
        return "formEntrenador";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/entrenadores";
    }
}
