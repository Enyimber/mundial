package com.mundial.app.Controlador;

import com.mundial.app.Entidades.Competicion;
import com.mundial.app.Repositorio.AsociacionRepositorio;
import com.mundial.app.Repositorio.ClubRepositorio;
import com.mundial.app.Repositorio.CompeticionRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/competiciones")
class CompeticionRestControlador {

    @Autowired CompeticionRepositorio repo;

    @GetMapping
    public List<Competicion> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Competicion> buscar(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Competicion crear(@RequestBody Competicion c) { return repo.save(c); }

    @PutMapping("/{id}")
    public ResponseEntity<Competicion> actualizar(@PathVariable String id, @RequestBody Competicion c) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        c.setId(id); return ResponseEntity.ok(repo.save(c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id); return ResponseEntity.noContent().build();
    }
}

@Controller
@RequestMapping("/competiciones")
class CompeticionWebControlador {

    @Autowired CompeticionRepositorio repo;
    @Autowired AsociacionRepositorio asociacionRepo;
    @Autowired ClubRepositorio clubRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("competiciones", repo.findAll());
        return "verCompeticion";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("competicion", new Competicion());
        model.addAttribute("asociaciones", asociacionRepo.findAll());
        model.addAttribute("clubs", clubRepo.findAll());
        return "formCompeticion";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Competicion c) {
        repo.save(c); return "redirect:/competiciones";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        Optional<Competicion> c = repo.findById(id);
        if (c.isEmpty()) return "redirect:/competiciones";
        model.addAttribute("competicion", c.get());
        model.addAttribute("asociaciones", asociacionRepo.findAll());
        model.addAttribute("clubs", clubRepo.findAll());
        return "formCompeticion";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id); return "redirect:/competiciones";
    }
}
