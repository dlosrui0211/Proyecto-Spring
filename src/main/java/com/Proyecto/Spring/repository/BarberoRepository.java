package com.Proyecto.Spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto.Spring.model.Barbero;

@Repository
public interface BarberoRepository extends JpaRepository<Barbero, Long> {
    List<Barbero> findByActivoTrue();
    List<Barbero> findByEspecialidadContainingIgnoreCase(String especialidad);
}
