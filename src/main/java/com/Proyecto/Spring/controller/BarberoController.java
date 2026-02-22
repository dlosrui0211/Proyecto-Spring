package com.Proyecto.Spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Proyecto.Spring.model.Barbero;
import com.Proyecto.Spring.service.BarberoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/barberos")
@RequiredArgsConstructor
public class BarberoController {

    private final BarberoService barberoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("barberos", barberoService.listarTodos());
        return "barberos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("barbero", new Barbero());
        return "barberos/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("barbero", barberoService.buscarPorId(id));
        return "barberos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("barbero") Barbero barbero,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "barberos/formulario";
        }
        barberoService.guardar(barbero);
        redirectAttributes.addFlashAttribute("success", "Barbero guardado correctamente");
        return "redirect:/barberos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        barberoService.eliminar(id);
        redirectAttributes.addFlashAttribute("success", "Barbero eliminado correctamente");
        return "redirect:/barberos";
    }
}
