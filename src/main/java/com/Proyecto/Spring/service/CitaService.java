package com.Proyecto.Spring.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.Proyecto.Spring.model.Cita;
import com.Proyecto.Spring.model.EstadoCita;
import com.Proyecto.Spring.repository.BarberoRepository;
import com.Proyecto.Spring.repository.CitaRepository;
import com.Proyecto.Spring.repository.ClienteRepository;
import com.Proyecto.Spring.repository.ServicioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CitaService {

    private final CitaRepository citaRepository;
    private final BarberoRepository barberoRepository;
    private final ClienteRepository clienteRepository;
    private final ServicioRepository servicioRepository;

    public List<Cita> listarTodas() {
        return citaRepository.findAll();
    }

    public Cita buscarPorId(Long id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con id: " + id));
    }

    public List<Cita> buscarPorFecha(LocalDate fecha) {
        return citaRepository.findByFecha(fecha);
    }

    public List<Cita> buscarPorBarbero(Long barberoId) {
        return citaRepository.findByBarberoId(barberoId);
    }

    public List<Cita> buscarPorCliente(Long clienteId) {
        return citaRepository.findByClienteId(clienteId);
    }

    public List<Cita> buscarPorEstado(EstadoCita estado) {
        return citaRepository.findByEstado(estado);
    }

    public Cita guardar(Cita cita) {
        // Resolver entidades relacionadas por id
        cita.setBarbero(barberoRepository.findById(cita.getBarbero().getId())
                .orElseThrow(() -> new RuntimeException("Barbero no encontrado")));
        cita.setCliente(clienteRepository.findById(cita.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado")));
        cita.setServicio(servicioRepository.findById(cita.getServicio().getId())
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado")));
        if (cita.getEstado() == null) {
            cita.setEstado(EstadoCita.PENDIENTE);
        }
        return citaRepository.save(cita);
    }

    public Cita cambiarEstado(Long id, EstadoCita nuevoEstado) {
        Cita cita = buscarPorId(id);
        cita.setEstado(nuevoEstado);
        return citaRepository.save(cita);
    }

    public void eliminar(Long id) {
        citaRepository.deleteById(id);
    }
}
