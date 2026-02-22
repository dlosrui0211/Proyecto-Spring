package com.Proyecto.Spring.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Proyecto.Spring.model.Cita;
import com.Proyecto.Spring.model.EstadoCita;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
    List<Cita> findByFecha(LocalDate fecha);
    List<Cita> findByBarberoId(Long barberoId);
    List<Cita> findByClienteId(Long clienteId);
    List<Cita> findByEstado(EstadoCita estado);
    List<Cita> findByFechaBetween(LocalDate inicio, LocalDate fin);
}
