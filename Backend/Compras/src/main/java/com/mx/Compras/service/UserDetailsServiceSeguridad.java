package com.mx.Compras.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mx.Compras.dao.UsuarioSeguridadDao;
import com.mx.Compras.segiridadEntity.UsuarioSeguridad;

@Service
public class UserDetailsServiceSeguridad implements UserDetailsService{
    @Autowired
    UsuarioSeguridadDao dao;
    
    @Autowired
    PasswordEncoder passwordEncoder;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UsuarioSeguridad user = dao.findByUsername(username).orElseThrow(
				()-> new UsernameNotFoundException("El usuario "+username+" no existe")
				);
		
		List<SimpleGrantedAuthority>listaPermisos = new ArrayList<>();
		user.getRoles().stream()
		    .forEach(role -> listaPermisos.add(new SimpleGrantedAuthority("ROLE_"+role.getRolename())));
		
		user.getRoles().stream()
		    .flatMap(role->role.getPermisos().stream())
		    .forEach(permiso -> listaPermisos.add(new SimpleGrantedAuthority(permiso.getPermiso())));
		
		return new User(user.getUsername(),user.getPassword(),true,true,true,true,listaPermisos) ;
	}
	
	public void guardar(UsuarioSeguridad user) {
	    user.setPassword(passwordEncoder.encode(user.getPassword()));
	    dao.save(user);
	}
}


