package com.mx.Compras.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mx.Compras.dao.CompraDao;
import com.mx.Compras.dao.CompraDetalleDao;
import com.mx.Compras.dto.CompraTotal;
import com.mx.Compras.dto.Respuesta;
import com.mx.Compras.entidad.Compra;
import com.mx.Compras.entidad.DetalleCompra;

@Service
public class CompraServicio {
	private CompraDao compraDao;
	private CompraDetalleDao compraDetalleDao;
	
	public CompraServicio(CompraDao compraDao, CompraDetalleDao compraDetalleDao) {
		this.compraDao = compraDao;
		this.compraDetalleDao = compraDetalleDao;
	}
	
	public ResponseEntity<List<CompraTotal>> listar(){
		if(compraDao.findAll().isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		
		List<CompraTotal> compraTotal = new ArrayList<>();
		List<Compra> listaCompra = compraDao.findAll();
		
		for(Compra c : listaCompra) {
			CompraTotal ct = new CompraTotal();
			ct.setIdCompra(c.getIdCompra());
			ct.setFecha(c.getFecha());
			ct.setProveedor(c.getProveedor());
			ct.setTotal(c.getTotal());
			List<DetalleCompra> detalleCompra = compraDetalleDao.findByIdCompra(c.getIdCompra());
			ct.setListaCompras(detalleCompra);
			compraTotal.add(ct);
		}
		
		return ResponseEntity.ok(compraTotal);
	}
	
	public void guardadoEditarCompra(CompraTotal compraTotal) {
		
		Compra compra = new Compra();
		
		compra.setIdCompra(compraTotal.getIdCompra());
		compra.setProveedor(compraTotal.getProveedor());
		compra.setFecha(compraTotal.getFecha());
		compra.setTotal(compraTotal.getTotal());
		
		compra = compraDao.save(compra);
		
		for(DetalleCompra dc : compraTotal.getListaCompras()) {
			dc.setIdCompra(compra.getIdCompra());
			compraDetalleDao.save(dc);
		}
	}
	
	public Respuesta guardar(CompraTotal compraTotal) {
		Respuesta rs = new Respuesta();
		
		if(compraTotal.getIdCompra() != null &&
				compraDao.existsById(compraTotal.getIdCompra())) {
			rs.setMensaje("El id ya existe");
			rs.setSuccess(false);
			rs.setObj(compraTotal.getIdCompra());
			return rs;
		}
		guardadoEditarCompra(compraTotal);
		
		rs.setMensaje("Se ha guardaro la compra");
		rs.setSuccess(true);
		rs.setObj(compraTotal);
		return rs;
	}
	
	public Respuesta editar(CompraTotal compraTotal) {
		Respuesta rs = new Respuesta();
		
		if(compraTotal.getIdCompra() != null &&
				compraDao.existsById(compraTotal.getIdCompra())) {
			guardadoEditarCompra(compraTotal);
			
			rs.setMensaje("La compra se ha editado exitosamente");
			rs.setSuccess(true);
			rs.setObj(compraTotal);
			return rs;
		}
		
		rs.setMensaje("La compra que quiere editar no existe");
		rs.setSuccess(false);
		rs.setObj(compraTotal.getIdCompra());
		return rs;
	}
	
	public Respuesta eliminar(int idCompra) {
		Respuesta rs = new Respuesta();
		Compra compra = compraDao.findById(idCompra).orElse(null);
		if(compra != null) {
			for(DetalleCompra dc : compraDetalleDao.findByIdCompra(idCompra)) {
				compraDetalleDao.delete(dc);
			}
			rs.setObj(compra);
			compraDao.delete(compra);
			rs.setMensaje("La compra ha sido eliminado");
			rs.setSuccess(true);
			return rs;
		}
		
		rs.setMensaje("La compra que quiere editar no existe");
		rs.setSuccess(false);
		rs.setObj(idCompra);
		return rs;
	}
	
	public ResponseEntity<CompraTotal> buscar(int idCompra){
		Compra compra = compraDao.findById(idCompra).orElse(null);
				
		if(compra != null) {
			CompraTotal ct = new CompraTotal();
			ct.setIdCompra(compra.getIdCompra());
			ct.setFecha(compra.getFecha());
			ct.setProveedor(compra.getProveedor());
			ct.setTotal(compra.getTotal());
			List<DetalleCompra> detalleCompra = compraDetalleDao.findByIdCompra(compra.getIdCompra());
			ct.setListaCompras(detalleCompra);
			return ResponseEntity.ok(ct);
		}
		return ResponseEntity.noContent().build();
	}
}
