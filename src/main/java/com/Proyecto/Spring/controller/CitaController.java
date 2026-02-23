package com.Proyecto.Spring.controller;

import java.time.LocalDate;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Proyecto.Spring.model.Cita;
import com.Proyecto.Spring.model.EstadoCita;
import com.Proyecto.Spring.service.CitaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaService citaService;

    @GetMapping
    public List<Cita> listar() {
        return citaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Cita obtener(@PathVariable Long id) {
        return citaService.buscarPorId(id);
    }

    @GetMapping("/fecha")
    public List<Cita> buscarPorFecha(@RequestParam LocalDate fecha) {
        return citaService.buscarPorFecha(fecha);
    }

    @GetMapping("/estado/{estado}")
    public List<Cita> buscarPorEstado(@PathVariable EstadoCita estado) {
        return citaService.buscarPorEstado(estado);
    }

    @PostMapping
    public Cita crear(@Valid @RequestBody Cita cita) {
        return citaService.guardar(cita);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Cita actualizar(@PathVariable Long id, @Valid @RequestBody Cita cita) {
        cita.setId(id);
        return citaService.guardar(cita);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/estado")
    public Cita cambiarEstado(@PathVariable Long id, @RequestParam EstadoCita estado) {
        return citaService.cambiarEstado(id, estado);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        citaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
