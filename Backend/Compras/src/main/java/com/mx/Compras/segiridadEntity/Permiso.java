package com.mx.Compras.segiridadEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PERMISOS")
public class Permiso {
	@Id
	@Column(name = "PERMISO_ID")
	private int idPermiso;
	@Column(name = "PERMISO_NAME")
	private String permiso;
	
	public Permiso() {
		
	}
	
	public Permiso(int idPermiso, String permiso) {
		this.idPermiso = idPermiso;
		this.permiso = permiso;
	}

	public int getIdPermiso() {
		return idPermiso;
	}

	public void setIdPermiso(int idPermiso) {
		this.idPermiso = idPermiso;
	}

	public String getPermiso() {
		return permiso;
	}

	public void setPermiso(String permiso) {
		this.permiso = permiso;
	}
}
