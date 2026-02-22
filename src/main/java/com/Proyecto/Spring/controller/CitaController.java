package com.Proyecto.Spring.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Proyecto.Spring.model.Cita;
import com.Proyecto.Spring.model.EstadoCita;
import com.Proyecto.Spring.service.BarberoService;
import com.Proyecto.Spring.service.CitaService;
import com.Proyecto.Spring.service.ClienteService;
import com.Proyecto.Spring.service.ServicioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaService citaService;
    private final BarberoService barberoService;
    private final ClienteService clienteService;
    private final ServicioService servicioService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("citas", citaService.listarTodas());
        return "citas/lista";
    }

    @GetMapping("/nueva")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cita", new Cita());
        model.addAttribute("barberos", barberoService.listarActivos());
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("servicios", servicioService.listarTodos());
        model.addAttribute("estados", EstadoCita.values());
        return "citas/formulario";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("cita", citaService.buscarPorId(id));
        model.addAttribute("barberos", barberoService.listarActivos());
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("servicios", servicioService.listarTodos());
        model.addAttribute("estados", EstadoCita.values());
        return "citas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("cita") Cita cita,
                          BindingResult result,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("barberos", barberoService.listarActivos());
            model.addAttribute("clientes", clienteService.listarTodos());
            model.addAttribute("servicios", servicioService.listarTodos());
            model.addAttribute("estados", EstadoCita.values());
            return "citas/formulario";
        }
        citaService.guardar(cita);
        redirectAttributes.addFlashAttribute("success", "Cita guardada correctamente");
        return "redirect:/citas";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/estado/{id}/{estado}")
    public String cambiarEstado(@PathVariable Long id,
                                @PathVariable EstadoCita estado,
                                RedirectAttributes redirectAttributes) {
        citaService.cambiarEstado(id, estado);
        redirectAttributes.addFlashAttribute("success", "Estado de la cita actualizado");
        return "redirect:/citas";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        citaService.eliminar(id);
        redirectAttributes.addFlashAttribute("success", "Cita eliminada correctamente");
        return "redirect:/citas";
    }
}
