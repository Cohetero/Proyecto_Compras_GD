package com.mx.Compras.entidad;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "Compra")
public class Compra {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "compra_seq")
	@SequenceGenerator(name = "compra_seq", sequenceName = "SEQ_COMPRA", allocationSize = 1)
	@Column(name = "id_compra")
	private Integer idCompra;
	private String proveedor;
	private Date fecha;
	private double total;
	
	public Compra() {
		
	}
	
	public Compra(Integer idCompra, String proveedor, Date fecha, double total) {
		this.idCompra = idCompra;
		this.proveedor = proveedor;
		this.fecha = fecha;
		this.total = total;
	}
	
	// Encapsulamiento
	public Integer getIdCompra() {
		return idCompra;
	}
	
	public void setIdCompra(Integer idCompra) {
		this.idCompra = idCompra;
	}
	
	public String getProveedor() {
		return proveedor;
	}
	
	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}
	
	
}
