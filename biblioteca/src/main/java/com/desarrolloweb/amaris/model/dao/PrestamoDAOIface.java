package com.desarrolloweb.amaris.model.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.desarrolloweb.amaris.model.entity.Prestamo;

public interface PrestamoDAOIface extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByUsuarioIdOrderByFechaDevolucionDesc(Long id);
}
