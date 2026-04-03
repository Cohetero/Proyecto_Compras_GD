package com.mx.Compras.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Compras.entidad.Compra;

public interface CompraDao extends JpaRepository<Compra, Integer>{

}
