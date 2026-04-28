package com.mx.Compras.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Compras.dto.LoginRequest;
import com.mx.Compras.dto.Respuesta;

@RestController
@RequestMapping("auth")
public class AuthController {
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping("login")
	public ResponseEntity<Respuesta> login(@RequestBody LoginRequest request){
		try {
			Authentication authentication =
					authenticationManager.authenticate(
							new UsernamePasswordAuthenticationToken(
									request.getUsername(),
									request.getPassword()
							)
					);
			Respuesta respuesta = new Respuesta();
			respuesta.setMensaje("Login exitoso");
			
			return ResponseEntity.ok(respuesta);
		} catch (Exception e) {
			Respuesta respuesta = new Respuesta();
			respuesta.setMensaje("Usuario o contraseña incorrectos");
			return ResponseEntity.status(401).body(respuesta);
		}
	}
}
