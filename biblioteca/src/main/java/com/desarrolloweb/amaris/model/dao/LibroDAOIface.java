package com.desarrolloweb.amaris.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.desarrolloweb.amaris.model.entity.Libro;

public interface LibroDAOIface extends JpaRepository<Libro, Long> {

    List<Libro> findByTituloLikeIgnoreCaseOrIsbnLikeIgnoreCase(String tituloLike, String isbnLike);

    // Solo libros disponibles
    List<Libro> findByDisponibleTrueAndTituloLikeIgnoreCaseOrDisponibleTrueAndIsbnLikeIgnoreCase(String tituloLike, String isbnLike);
}
