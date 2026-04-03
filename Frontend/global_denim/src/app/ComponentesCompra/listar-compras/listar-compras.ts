import { Component, inject } from '@angular/core';
import { Router } from '@angular/router';
import { ServicioCompra } from '../../Servicios/servicio-compra';
import { CompraTotal } from '../../Models/CompraTotal';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-listar-compras',
  imports: [CommonModule, FormsModule],
  templateUrl: './listar-compras.html',
  styleUrl: './listar-compras.css',
})
export class ListarCompras {
  router = inject(Router);
  service = inject(ServicioCompra);
  compras!:CompraTotal[];
  compra:CompraTotal = new CompraTotal();
  idBuscar!:number;

  ngOnInit(){
    this.service.listar().subscribe(data =>{
      this.compras = data;
      if(this.compras == null){
        Swal.fire({title:'Error!',text:'No hay Compras que mostrar',icon:'error',confirmButtonText:'Close'});
      }
    });
  }

  guardar(){
    this.router.navigate(['guardarCompra']);
  }

  editar(c:CompraTotal){
    localStorage.setItem("compra", JSON.stringify(c));
    this.router.navigate(['editarCompra']);
  }

  eliminar(c:CompraTotal){
    localStorage.setItem("compra", JSON.stringify(c));
    this.router.navigate(['eliminarCompra']);
  }

  buscarDetalle(c:CompraTotal){
    this.service.buscar(c.idCompra).subscribe(data =>{
      this.compra = data;
    });
  }

  buscarCompra(){
    this.service.buscar(this.idBuscar).subscribe(data =>{
      this.compra = data;
      if(this.compra == null){
        Swal.fire({title:'Error!',text:'No se encontro la compra que busco',icon:'error',confirmButtonText:'Close'});
      }
    });
  }
}
