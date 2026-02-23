package com.Proyecto.Spring.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Proyecto.Spring.model.Barbero;
import com.Proyecto.Spring.service.BarberoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/barberos")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class BarberoController {

    private final BarberoService barberoService;

    @GetMapping
    public List<Barbero> listar() {
        return barberoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Barbero obtener(@PathVariable Long id) {
        return barberoService.buscarPorId(id);
    }

    @PostMapping
    public Barbero crear(@Valid @RequestBody Barbero barbero) {
        return barberoService.guardar(barbero);
    }

    @PutMapping("/{id}")
    public Barbero actualizar(@PathVariable Long id, @Valid @RequestBody Barbero barbero) {
        barbero.setId(id);
        return barberoService.guardar(barbero);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        barberoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
