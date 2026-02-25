package com.desarrolloweb.amaris.model.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.desarrolloweb.amaris.model.dao.LibroDAOIface;
import com.desarrolloweb.amaris.model.dao.PrestamoDAOIface;
import com.desarrolloweb.amaris.model.dao.UsuarioDAOIface;
import com.desarrolloweb.amaris.model.entity.Libro;
import com.desarrolloweb.amaris.model.entity.Prestamo;
import com.desarrolloweb.amaris.model.entity.Usuario;

@Service
public class BibliotecaService implements BibliotecaServiceIface {

    private final UsuarioDAOIface usuarioDAO;
    private final LibroDAOIface libroDAO;
    private final PrestamoDAOIface prestamoDAO;

    public BibliotecaService(UsuarioDAOIface usuarioDAO,
                             LibroDAOIface libroDAO,
                             PrestamoDAOIface prestamoDAO) {
        this.usuarioDAO = usuarioDAO;
        this.libroDAO = libroDAO;
        this.prestamoDAO = prestamoDAO;
    }

    // ===== Usuario =====
    @Override
    @Transactional(readOnly = true)
    public List<Usuario> buscarUsuariosTodos() {
        return usuarioDAO.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Usuario> buscarUsuariosTodos(Pageable pageable) {
        return usuarioDAO.findAll(pageable);
    }

    @Override
    @Transactional
    public void guardarUsuario(Usuario usuario) {
        usuarioDAO.save(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario buscarUsuarioPorId(Long id) {
        return usuarioDAO.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void eliminarUsuarioPorId(Long id) {
        usuarioDAO.deleteById(id);
    }

    // ===== Libro =====
    @Override
    @Transactional(readOnly = true)
    public List<Libro> buscarLibrosTodos() {
        return libroDAO.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Libro> buscarLibrosTodos(Pageable pageable) {
        return libroDAO.findAll(pageable);
    }

    @Override
    @Transactional
    public void guardarLibro(Libro libro) {
        libroDAO.save(libro);
    }

    @Override
    @Transactional(readOnly = true)
    public Libro buscarLibroPorId(Long id) {
        return libroDAO.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void eliminarLibroPorId(Long id) {
        libroDAO.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Libro> buscarLibrosPorTituloOIsbn(String term) {
        String like = "%" + term + "%";
        return libroDAO.findByDisponibleTrueAndTituloLikeIgnoreCaseOrDisponibleTrueAndIsbnLikeIgnoreCase(like, like);
    }

    // ===== Préstamo =====
    @Override
    @Transactional(readOnly = true)
    public List<Prestamo> buscarPrestamosTodos() {
        return prestamoDAO.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Prestamo> buscarPrestamosTodos(Pageable pageable) {
        return prestamoDAO.findAll(pageable);
    }

    @Override
    @Transactional
    public void guardarPrestamo(Prestamo prestamo) {
        // Corrección: asegurar que el libro se cargue desde BD para validar 'disponible'
        if (prestamo.getLibro() == null || prestamo.getLibro().getId() == null) {
            throw new IllegalArgumentException("El préstamo debe tener un libro.");
        }

        Long libroId = prestamo.getLibro().getId();
        Libro libro = libroDAO.findById(libroId)
                .orElseThrow(() -> new IllegalArgumentException("El libro no existe."));

        if (!libro.isDisponible()) {
            throw new IllegalStateException("El libro ya está prestado y no está disponible.");
        }

        // bloquear libro y guardar préstamo
        libro.setDisponible(false);
        libroDAO.save(libro);

        prestamo.setLibro(libro);
        prestamoDAO.save(prestamo);
    }

    @Override
    @Transactional(readOnly = true)
    public Prestamo buscarPrestamoPorId(Long id) {
        return prestamoDAO.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void eliminarPrestamoPorId(Long id) {
        prestamoDAO.findById(id).ifPresent(p -> {
            Libro libro = p.getLibro();
            if (libro != null) {
                libro.setDisponible(true); // liberar libro
                libroDAO.save(libro);
            }
            prestamoDAO.delete(p);
        });
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<Prestamo> buscarPrestamosPorUsuario(Long usuarioId) {
        return prestamoDAO.findByUsuarioIdOrderByFechaDevolucionDesc(usuarioId);
    }

}
