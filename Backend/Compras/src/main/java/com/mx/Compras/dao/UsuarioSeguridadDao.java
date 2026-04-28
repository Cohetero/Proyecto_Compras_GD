package com.mx.Compras.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Compras.segiridadEntity.UsuarioSeguridad;

public interface UsuarioSeguridadDao extends JpaRepository<UsuarioSeguridad,Integer>{
	Optional<UsuarioSeguridad> findByUsername(String username);
}
