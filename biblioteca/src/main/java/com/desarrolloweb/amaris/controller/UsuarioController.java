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

import com.desarrolloweb.amaris.model.entity.Usuario;
import com.desarrolloweb.amaris.model.service.BibliotecaServiceIface;
import com.desarrolloweb.amaris.utils.paginator.PageRender;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final BibliotecaServiceIface service;

    public UsuarioController(BibliotecaServiceIface service) {
        this.service = service;
    }

    // LISTAR (con paginación)
    @GetMapping
    public String listar(@RequestParam(name = "page", defaultValue = "0") int page, Model model) {
        Page<Usuario> pageUsuarios = service.buscarUsuariosTodos(PageRequest.of(page, 10));
        model.addAttribute("usuarios", pageUsuarios.getContent());
        model.addAttribute("page", new PageRender<>("/usuarios", pageUsuarios));
        model.addAttribute("msg", "Usuarios");
        return "usuario/listado_usuarios";
    }

    // NUEVO
    @GetMapping("/form")
    public String crear(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("msg", "Nuevo Usuario");
        return "usuario/formulario_usuario";
    }

    // EDITAR
    @GetMapping("/form/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        Usuario u = service.buscarUsuarioPorId(id);
        if (u == null) {
            flash.addFlashAttribute("error", "El usuario no existe");
            return "redirect:/usuarios";
        }
        model.addAttribute("usuario", u);   // <-- importante en el modelo
        model.addAttribute("msg", "Editar Usuario");
        return "usuario/formulario_usuario"; // <-- nombre exacto de la vista
    }

    // GUARDAR (crear/editar)
    @PostMapping("/form")
    public String guardar(@Valid @ModelAttribute("usuario") Usuario usuario,
                          BindingResult result,
                          RedirectAttributes flash,
                          Model model) {
        if (result.hasErrors()) {
            model.addAttribute("msg", usuario.getId() == null ? "Nuevo Usuario" : "Editar Usuario");
            return "usuario/formulario_usuario";
        }
        boolean edicion = (usuario.getId() != null);
        service.guardarUsuario(usuario);
        flash.addFlashAttribute("success", edicion ? "Usuario actualizado correctamente" : "Usuario creado correctamente");
        return "redirect:/usuarios";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        service.eliminarUsuarioPorId(id);
        flash.addFlashAttribute("success", "Usuario eliminado");
        return "redirect:/usuarios";
    }
    @GetMapping("/ver/{id}")
public String ver(@PathVariable Long id, org.springframework.ui.Model model,
                  org.springframework.web.servlet.mvc.support.RedirectAttributes flash) {
    var u = service.buscarUsuarioPorId(id);
    if (u == null) {
        flash.addFlashAttribute("error", "El usuario no existe");
        return "redirect:/usuarios";
    }
    var prestamos = service.buscarPrestamosPorUsuario(id);
    model.addAttribute("usuario", u);
    model.addAttribute("prestamos", prestamos);
    model.addAttribute("msg", "Detalle de Usuario");
    return "usuario/detalle_usuario";
}

}
