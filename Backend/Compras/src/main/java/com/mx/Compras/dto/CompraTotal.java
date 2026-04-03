package com.mx.Compras.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.mx.Compras.entidad.Compra;
import com.mx.Compras.entidad.DetalleCompra;

public class CompraTotal extends Compra{
	private List<DetalleCompra> listaCompras = new ArrayList<>();
	
	public CompraTotal() {
		super();
	}
	
	public CompraTotal(int idCompra, String proveedor, Date fecha, double total, List<DetalleCompra> listaCompras) {
		super(idCompra, proveedor, fecha, total);
		this.listaCompras = listaCompras;
	}
	
	public List<DetalleCompra> getListaCompras(){
		return listaCompras;
	}
	
	public void setListaCompras(List<DetalleCompra> listaComoras) {
		this.listaCompras = listaComoras;
	}
}
