import { CompraDetalle } from "./CompraDetalle";

export class CompraTotal{
    idCompra!:number;
    proveedor!:String;
    fecha!:Date;
    total!:number;
    listaCompras:CompraDetalle[] = [];
}