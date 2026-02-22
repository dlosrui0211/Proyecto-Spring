package com.Proyecto.Spring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Proyecto.Spring.model.Barbero;
import com.Proyecto.Spring.repository.BarberoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BarberoService {

    private final BarberoRepository barberoRepository;

    public List<Barbero> listarTodos() {
        return barberoRepository.findAll();
    }

    public List<Barbero> listarActivos() {
        return barberoRepository.findByActivoTrue();
    }

    public Barbero buscarPorId(Long id) {
        return barberoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado con id: " + id));
    }

    public Barbero guardar(Barbero barbero) {
        return barberoRepository.save(barbero);
    }

    public void eliminar(Long id) {
        barberoRepository.deleteById(id);
    }
}
