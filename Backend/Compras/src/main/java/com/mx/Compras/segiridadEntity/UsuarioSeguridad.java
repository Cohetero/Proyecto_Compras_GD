package com.mx.Compras.segiridadEntity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "USUARIOS")
public class UsuarioSeguridad {
	@Id
    private int id;
    private String username;
    private String password;
    @Column(name = "CUENTA_NO_EXPIRO")
    private int expiracion;
    @Column(name = "CUENTA_NO_BLOQUEADA")
    private int bloqueada;
    @Column(name = "CREDENCIAL_NO_EXPIRA")
    private int credencialExpirada;
    @Column(name = "ESTA_HABILITADA")
    private int habilitada;
    
    @ManyToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    @JoinTable(
    		name = "USUARIOS_ROLES",
    		joinColumns = @JoinColumn(name = "USER_ID"),
    		inverseJoinColumns = @JoinColumn(name ="ID_ROLE")
    		)
    List<Rol>roles = new ArrayList<>();
    
    public UsuarioSeguridad() {
    	
    }
    
    public UsuarioSeguridad(int id, String username, String password,
    		int expiracion, int bloqueada, int credencialExpirada, int habilitada, List<Rol> roles) {
    	this.id = id;
    	this.username = username;
    	this.password = password;
    	this.expiracion = expiracion;
    	this.bloqueada = bloqueada;
    	this.credencialExpirada = credencialExpirada;
    	this.habilitada = habilitada;
    	this.roles = roles;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getExpiracion() {
		return expiracion;
	}

	public void setExpiracion(int expiracion) {
		this.expiracion = expiracion;
	}

	public int getBloqueada() {
		return bloqueada;
	}

	public void setBloqueada(int bloqueada) {
		this.bloqueada = bloqueada;
	}

	public int getCredencialExpirada() {
		return credencialExpirada;
	}

	public void setCredencialExpirada(int credencialExpirada) {
		this.credencialExpirada = credencialExpirada;
	}

	public int getHabilitada() {
		return habilitada;
	}

	public void setHabilitada(int habilitada) {
		this.habilitada = habilitada;
	}

	public List<Rol> getRoles() {
		return roles;
	}

	public void setRoles(List<Rol> roles) {
		this.roles = roles;
	}
}
