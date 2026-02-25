package com.desarrolloweb.amaris.model.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.desarrolloweb.amaris.model.entity.Usuario;

public interface UsuarioDAOIface extends JpaRepository<Usuario, Long> { }
