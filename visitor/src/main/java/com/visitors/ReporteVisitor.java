package com.visitors;

import com.products.ProductoDigital;
import com.products.ProductoFisico;

public class ReporteVisitor implements Visitor {
    @Override
    public void visit(ProductoFisico p) {
        double total = p.getPrecio() + p.getCostoEnvio();
        System.out.println("Reporte Físico -> Nombre: " + p.getNombre() + " | Precio: $" + p.getPrecio() + 
                           " | Peso: " + p.getPeso() + "kg | Envío: $" + p.getCostoEnvio() + " | Total Base: $" + total);
    }

    @Override
    public void visit(ProductoDigital p) {
        System.out.println("Reporte Digital -> Nombre: " + p.getNombre() + " | Precio: $" + p.getPrecio() + 
                           " | Licencia: " + p.getLicencia() + " | Expira en: " + p.getDiasExpiracion() + 
                           " días | Total Base: $" + p.getPrecio());
    }
}
