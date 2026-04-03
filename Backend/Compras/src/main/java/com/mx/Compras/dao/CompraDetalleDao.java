package com.mx.Compras.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Compras.entidad.DetalleCompra;

public interface CompraDetalleDao extends JpaRepository<DetalleCompra, Integer>{
	List<DetalleCompra> findByIdCompra(int idCompra);
}
