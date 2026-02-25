package com.desarrolloweb.amaris.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.desarrolloweb.amaris.model.entity.Libro;
import com.desarrolloweb.amaris.model.service.BibliotecaServiceIface;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/libros")
public class LibroController {

    private final BibliotecaServiceIface service;

    public LibroController(BibliotecaServiceIface service) {
        this.service = service;
    }

    // LISTAR (con paginación opcional)
    @GetMapping
    public String listar(@RequestParam(name = "page", defaultValue = "0") int page, Model model) {
        Page<Libro> pageLibros = service.buscarLibrosTodos(PageRequest.of(page, 10));
        model.addAttribute("libros", pageLibros.getContent());
        model.addAttribute("page", new com.desarrolloweb.amaris.utils.paginator.PageRender<>("/libros", pageLibros));
        model.addAttribute("msg", "Libros");
        return "libro/listado_libros";
    }

    // NUEVO
    @GetMapping("/form")
    public String crear(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("msg", "Nuevo Libro");
        return "libro/formulario_libro";
    }

    // EDITAR
    @GetMapping("/form/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        Libro libro = service.buscarLibroPorId(id);
        if (libro == null) {
            flash.addFlashAttribute("error", "El libro no existe");
            return "redirect:/libros";
        }
        model.addAttribute("libro", libro);       // <- importante
        model.addAttribute("msg", "Editar Libro");
        return "libro/formulario_libro";          // <- nombre exacto de la vista
    }

    // GUARDAR (crear/editar)
    @PostMapping("/form")
    public String guardar(@Valid @ModelAttribute("libro") Libro libro,
                          BindingResult result,
                          RedirectAttributes flash,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("msg", libro.getId() == null ? "Nuevo Libro" : "Editar Libro");
            return "libro/formulario_libro";
        }
        service.guardarLibro(libro);
        flash.addFlashAttribute("success",
                (libro.getId() != null ? "Libro actualizado" : "Libro creado") + " correctamente");
        return "redirect:/libros";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        service.eliminarLibroPorId(id);
        flash.addFlashAttribute("success", "Libro eliminado");
        return "redirect:/libros";
    }

    @GetMapping(value = "/cargar/{term}", produces = "application/json")
@org.springframework.web.bind.annotation.ResponseBody
public java.util.List<Libro> cargarLibros(@PathVariable String term) {
    return service.buscarLibrosPorTituloOIsbn(term);
}
}
