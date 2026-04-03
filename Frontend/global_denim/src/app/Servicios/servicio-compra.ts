import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { CompraTotal } from '../Models/CompraTotal';
import { Respuesta } from '../Models/Respuesta';

@Injectable({
  providedIn: 'root',
})
export class ServicioCompra {
  http = inject(HttpClient);

  listar(){
    return this.http.get<CompraTotal[]>("http://localhost:9005/compras/listar");
  }

  guardar(c:CompraTotal){
    return this.http.post<Respuesta>("http://localhost:9005/compras/guardar",c);
  }

  editar(c:CompraTotal){
    return this.http.put<Respuesta>("http://localhost:9005/compras/editar",c);
  }

  eliminar(id:number){
    return this.http.delete<Respuesta>("http://localhost:9005/compras/eliminar/"+id);
  }

  buscar(id:number){
    return this.http.get<CompraTotal>("http://localhost:9005/compras/buscar/"+id);
  }
}
