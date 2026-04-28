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
@Table(name = "ROLES")
public class Rol {
	@Id
	@Column(name = "ROLE_ID")
    private int idRol;
	@Column(name = "ROLE_NAME")
	private String rolename;
	
	@ManyToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
	@JoinTable(
			name = "ROLES_PERMISOS",
			joinColumns = @JoinColumn(name = "ID_ROLE"),
			inverseJoinColumns = @JoinColumn(name = "ID_PERMISO")
			)
	List<Permiso>permisos = new ArrayList<>();
	
	public Rol() {
		
	}
	
	public Rol(int idRol, String rolename, List<Permiso> permisos) {
		this.idRol = idRol;
		this.rolename = rolename;
		this.permisos = permisos;
	}

	public int getIdRol() {
		return idRol;
	}

	public void setIdRol(int idRol) {
		this.idRol = idRol;
	}

	public String getRolename() {
		return rolename;
	}

	public void setRolename(String rolename) {
		this.rolename = rolename;
	}

	public List<Permiso> getPermisos() {
		return permisos;
	}

	public void setPermisos(List<Permiso> permisos) {
		this.permisos = permisos;
	}
}
