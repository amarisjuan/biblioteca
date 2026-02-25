package com.desarrolloweb.amaris.model.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.desarrolloweb.amaris.model.entity.Libro;
import com.desarrolloweb.amaris.model.entity.Prestamo;
import com.desarrolloweb.amaris.model.entity.Usuario;

public interface BibliotecaServiceIface {

  
    List<Usuario> buscarUsuariosTodos();
    Page<Usuario> buscarUsuariosTodos(Pageable pageable);
    void guardarUsuario(Usuario usuario);
    Usuario buscarUsuarioPorId(Long id);
    void eliminarUsuarioPorId(Long id);

   
    List<Libro> buscarLibrosTodos();
    Page<Libro> buscarLibrosTodos(Pageable pageable);
    void guardarLibro(Libro libro);
    Libro buscarLibroPorId(Long id);
    void eliminarLibroPorId(Long id);
    List<Libro> buscarLibrosPorTituloOIsbn(String term); 

   List<com.desarrolloweb.amaris.model.entity.Prestamo> buscarPrestamosPorUsuario(Long usuarioId);

    List<Prestamo> buscarPrestamosTodos();
    Page<Prestamo> buscarPrestamosTodos(Pageable pageable);
    void guardarPrestamo(Prestamo prestamo);     
    Prestamo buscarPrestamoPorId(Long id);
    void eliminarPrestamoPorId(Long id);         
}
