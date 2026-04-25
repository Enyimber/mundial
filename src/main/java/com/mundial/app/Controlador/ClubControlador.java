package com.mundial.app.Controlador;

import com.mundial.app.Entidades.Club;
import com.mundial.app.Repositorio.AsociacionRepositorio;
import com.mundial.app.Repositorio.ClubRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// ---- REST API ----
@RestController
@RequestMapping("/api/clubs")
class ClubRestControlador {

    @Autowired ClubRepositorio repo;

    @GetMapping
    public List<Club> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Club> buscar(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Club crear(@RequestBody Club club) { return repo.save(club); }

    @PutMapping("/{id}")
    public ResponseEntity<Club> actualizar(@PathVariable String id, @RequestBody Club club) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        club.setId(id);
        return ResponseEntity.ok(repo.save(club));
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
@RequestMapping("/clubs")
class ClubWebControlador {

    @Autowired ClubRepositorio repo;
    @Autowired AsociacionRepositorio asociacionRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clubs", repo.findAll());
        return "verClub";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("club", new Club());
        model.addAttribute("asociaciones", asociacionRepo.findAll());
        return "formClub";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Club club) {
        repo.save(club);
        return "redirect:/clubs";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        Optional<Club> club = repo.findById(id);
        if (club.isEmpty()) return "redirect:/clubs";
        model.addAttribute("club", club.get());
        model.addAttribute("asociaciones", asociacionRepo.findAll());
        return "formClub";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/clubs";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable String id, Model model) {
        Optional<Club> club = repo.findById(id);
        if (club.isEmpty()) return "redirect:/clubs";
        model.addAttribute("club", club.get());
        return "verClubDetalle";
    }
}
