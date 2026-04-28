package com.mx.Compras.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Compras.dto.CompraTotal;
import com.mx.Compras.dto.Respuesta;
import com.mx.Compras.segiridadEntity.UsuarioSeguridad;
import com.mx.Compras.service.CompraServicio;
import com.mx.Compras.service.UserDetailsServiceSeguridad;

@RestController
@RequestMapping("compras")
//@CrossOrigin
public class CompraController {
	@Autowired
	CompraServicio servicio;
	
	@Autowired
	UserDetailsServiceSeguridad seguridad;
	
	@GetMapping("listar")
	public ResponseEntity<List<CompraTotal>> listar(){
		return servicio.listar();
	}
	
	@PostMapping("guardar")
	public Respuesta guardar(@RequestBody CompraTotal compraTotal) {
		return servicio.guardar(compraTotal);
	}
	
	@PutMapping("editar")
	public Respuesta editar(@RequestBody CompraTotal compraTotal) {
		return servicio.editar(compraTotal);
	}
	
	@DeleteMapping("eliminar/{id}")
	public Respuesta eliminar(@PathVariable("id") int id) {
		return servicio.eliminar(id);
	}
	
	@GetMapping("buscar/{id}")
	public ResponseEntity<CompraTotal> buscar(@PathVariable("id") int id){
		return servicio.buscar(id);
	}
	
	@PostMapping("guardarUsuario")
	public void guardar(@RequestBody UsuarioSeguridad user) {
		seguridad.guardar(user);
	}
}
