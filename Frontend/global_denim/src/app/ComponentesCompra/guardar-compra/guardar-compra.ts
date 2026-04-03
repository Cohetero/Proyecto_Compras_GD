import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ServicioCompra } from '../../Servicios/servicio-compra';
import { CompraTotal } from '../../Models/CompraTotal';
import { Respuesta } from '../../Models/Respuesta';
import { CompraDetalle } from '../../Models/CompraDetalle';
import { CommonModule } from '@angular/common';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-compra',
  imports: [FormsModule, CommonModule],
  templateUrl: './guardar-compra.html',
  styleUrl: './guardar-compra.css',
})
export class GuardarCompra {
  router = inject(Router);
  service = inject(ServicioCompra);
  compra:CompraTotal = new CompraTotal();
  respuesta!:Respuesta;

  agregarDetalle(){
    const detalle = new CompraDetalle();

    detalle.idProducto = 0;
    detalle.cantidad = 0;
    detalle.precioUnitario = 0;

    this.compra.listaCompras.push(detalle);
    this.calcularTotal();
  }

  eliminarDetalle(index:number){
    this.compra.listaCompras.splice(index,1);
    this.calcularTotal();
  }

  calcularTotal(){
    this.compra.total = 0;
    this.compra.listaCompras.forEach(d => {
      this.compra.total += d.cantidad * d.precioUnitario;
    })
  }

  ngOnInit(){
    this.compra.listaCompras = [];
    //this.agregarDetalle();
  }

  guardar(){
    this.calcularTotal();
    if(this.compra.proveedor == null){
      Swal.fire({title:'Error!',text:'El campo Proveedor esta vacio',icon:'error',confirmButtonText:'Close'});
    }else if(this.compra.fecha == null){
      Swal.fire({title:'Error!',text:'El campo Fecha esta vacio',icon:'error',confirmButtonText:'Close'});
    }else if(this.compra.listaCompras.length === 0){
      Swal.fire({title:'Error!',text:'No tiene detalles la compra',icon:'error',confirmButtonText:'Close'});
    }else{
      this.service.guardar(this.compra).subscribe(data =>{
        this.respuesta = data;
        if(this.respuesta.success == false){
          Swal.fire({title:'Error!',text:this.respuesta.mensaje.toString(),icon:'error',confirmButtonText:'Close'});
        }else{
          Swal.fire({title:'OK',text:this.respuesta.mensaje.toString(),icon:'success',confirmButtonText:'Close'});
          this.router.navigate(['listarCompras']);
        }
      })
    }
  }
}
