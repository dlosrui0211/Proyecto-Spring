package com.Proyecto.Spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.Proyecto.Spring.service.BarberoService;
import com.Proyecto.Spring.service.CitaService;
import com.Proyecto.Spring.service.ClienteService;
import com.Proyecto.Spring.service.ServicioService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CitaService citaService;
    private final BarberoService barberoService;
    private final ClienteService clienteService;
    private final ServicioService servicioService;

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalBarberos", barberoService.listarTodos().size());
        model.addAttribute("totalClientes", clienteService.listarTodos().size());
        model.addAttribute("totalServicios", servicioService.listarTodos().size());
        model.addAttribute("totalCitas", citaService.listarTodas().size());
        model.addAttribute("citasHoy", citaService.buscarPorFecha(java.time.LocalDate.now()).size());
        model.addAttribute("serviciosDisponibles", servicioService.listarTodos());
        return "dashboard";
    }
}
