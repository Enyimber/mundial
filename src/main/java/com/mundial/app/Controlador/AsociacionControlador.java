package com.mundial.app.Controlador;

import com.mundial.app.Entidades.Asociacion;
import com.mundial.app.Repositorio.AsociacionRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/asociaciones")
class AsociacionRestControlador {

    @Autowired AsociacionRepositorio repo;

    @GetMapping
    public List<Asociacion> listar() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Asociacion> buscar(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Asociacion crear(@RequestBody Asociacion a) { return repo.save(a); }

    @PutMapping("/{id}")
    public ResponseEntity<Asociacion> actualizar(@PathVariable String id, @RequestBody Asociacion a) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        a.setId(id); return ResponseEntity.ok(repo.save(a));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id); return ResponseEntity.noContent().build();
    }
}

@Controller
@RequestMapping("/asociaciones")
class AsociacionWebControlador {

    @Autowired AsociacionRepositorio repo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("asociaciones", repo.findAll());
        return "verAsociacion";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("asociacion", new Asociacion());
        return "formAsociacion";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Asociacion a) {
        repo.save(a); return "redirect:/asociaciones";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        Optional<Asociacion> a = repo.findById(id);
        if (a.isEmpty()) return "redirect:/asociaciones";
        model.addAttribute("asociacion", a.get());
        return "formAsociacion";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id); return "redirect:/asociaciones";
    }
}
