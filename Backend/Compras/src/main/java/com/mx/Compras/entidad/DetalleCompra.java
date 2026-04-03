package com.mx.Compras.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "DETALLE_COMPRA")
public class DetalleCompra {
	@Id
	@GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "detalle_seq"
    )
    @SequenceGenerator(
        name = "detalle_seq",
        sequenceName = "SEQ_DETALLE_COMPRA",
        allocationSize = 1
    )
	@Column(name = "id_detalle")
	private Integer idDetalle;
	@Column(name = "id_compra")
	private Integer idCompra;
	@Column(name = "id_producto")
	private int idProducto;
	private int cantidad;
	@Column(name = "precio_unitario")
	private double precioUnitario;
	
	public DetalleCompra() {
		
	}
	
	public DetalleCompra(Integer idDetalle, Integer idCompra, int idProducto, int cantidad, double precioUnitario) {
		this.idDetalle = idDetalle;
		this.idCompra = idCompra;
		this.idProducto = idProducto;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
	}
	
	public Integer getIdDetalle() {
		return idDetalle;
	}
	
	public void setIdDetalle(Integer idDetalle) {
		this.idDetalle = idDetalle;
	}
	
	public Integer getIdCompra() {
		return idCompra;
	}
	
	public void setIdCompra(Integer idCompra) {
		this.idCompra = idCompra;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}
	
	
}
