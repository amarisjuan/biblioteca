package com.desarrolloweb.amaris.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.desarrolloweb.amaris.model.entity.Prestamo;
import com.desarrolloweb.amaris.model.service.BibliotecaServiceIface;
import com.desarrolloweb.amaris.utils.paginator.PageRender;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/prestamos")
public class PrestamoController {

    private final BibliotecaServiceIface service;

    // Inyección por constructor (sin @Autowired)
    public PrestamoController(BibliotecaServiceIface service) {
        this.service = service;
    }

    // Listado con paginación
    @GetMapping
    public String listar(@RequestParam(name = "page", defaultValue = "0") int page, Model model) {
        Page<Prestamo> prestamos = service.buscarPrestamosTodos(PageRequest.of(page, 5));
        PageRender<Prestamo> pageRender = new PageRender<>("/prestamos", prestamos);

        model.addAttribute("titulo", "Listado de Préstamos");
        model.addAttribute("prestamos", prestamos);
        model.addAttribute("page", pageRender);
        return "prestamo/listado_prestamos";
    }

    // Mostrar formulario
    @GetMapping("/form")
    public String crear(Model model) {
        model.addAttribute("prestamo", new Prestamo());
        model.addAttribute("usuarios", service.buscarUsuariosTodos());
        model.addAttribute("libros", service.buscarLibrosTodos());
        return "prestamo/formulario_prestamo";
    }

    // Guardar
    @PostMapping("/form")
    public String guardar(@Valid Prestamo prestamo, BindingResult result, Model model) {
        if (result.hasErrors()) {
            // recargar combos si hay errores de validación
            model.addAttribute("usuarios", service.buscarUsuariosTodos());
            model.addAttribute("libros", service.buscarLibrosTodos());
            return "prestamo/formulario_prestamo";
        }

        try {
            service.guardarPrestamo(prestamo); // regla: marca libro NO disponible
        } catch (IllegalArgumentException | IllegalStateException e) {
            // regla de negocio (libro no disponible, etc.)
            model.addAttribute("error", e.getMessage());
            model.addAttribute("usuarios", service.buscarUsuariosTodos());
            model.addAttribute("libros", service.buscarLibrosTodos());
            return "prestamo/formulario_prestamo";
        }

        return "redirect:/prestamos";
    }

    // Eliminar
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminarPrestamoPorId(id); // regla: libera el libro (disponible=true)
        return "redirect:/prestamos";
    }
}
