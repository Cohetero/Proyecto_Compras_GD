import { Routes } from '@angular/router';
import { ListarCompras } from './ComponentesCompra/listar-compras/listar-compras';
import { GuardarCompra } from './ComponentesCompra/guardar-compra/guardar-compra';
import { EditarCompra } from './ComponentesCompra/editar-compra/editar-compra';
import { EliminarCompra } from './ComponentesCompra/eliminar-compra/eliminar-compra';

export const routes: Routes = [
    {path:'',redirectTo:'listarCompras',pathMatch:'full'},
    {path:'listarCompras', component:ListarCompras},
    {path:'guardarCompra', component:GuardarCompra},
    {path:'editarCompra', component:EditarCompra},
    {path:'eliminarCompra', component:EliminarCompra}
];
