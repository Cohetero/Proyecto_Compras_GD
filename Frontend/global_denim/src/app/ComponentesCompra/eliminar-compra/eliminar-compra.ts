import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ServicioCompra } from '../../Servicios/servicio-compra';
import { CompraTotal } from '../../Models/CompraTotal';
import { Respuesta } from '../../Models/Respuesta';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-eliminar-compra',
  imports: [FormsModule, CommonModule],
  templateUrl: './eliminar-compra.html',
  styleUrl: './eliminar-compra.css',
})
export class EliminarCompra {
  router = inject(Router);
  service = inject(ServicioCompra);
  compra:CompraTotal = new CompraTotal();
  respuesta!:Respuesta;

  ngOnInit(){
    this.compra.listaCompras = [];
    var aux = localStorage.getItem("compra")
    this.compra = JSON.parse(String(aux));
  }

  eliminar(){
    Swal.fire({
      title: '¿Estás seguro?',
      text: 'Esta Mascota se eliminará permanentemente',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'Cancelar',
      confirmButtonColor: '#d33',
      cancelButtonColor: '#3085d6'
    }).then((result) =>{
      if(result.isConfirmed){
        this.service.eliminar(this.compra.idCompra).subscribe(data => {
          this.respuesta = data;
          if(this.respuesta.success == false){
            Swal.fire({title:'Error',text:this.respuesta.mensaje.toString(),icon:'error'});
          }else{
            Swal.fire({title:'Ok',text:this.respuesta.mensaje.toString(),icon:'success'});
            this.router.navigate(['listarCompras']);
          }
        });
      }
    });
  }
}
