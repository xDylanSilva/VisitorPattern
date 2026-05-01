package com.visitors;

import com.products.ProductoDigital;
import com.products.ProductoFisico;

public class ImpuestoVisitor implements Visitor {
    @Override
    public void visit(ProductoFisico p) {
        double impuesto = (p.getPrecio() * 0.19) + (p.getCostoEnvio() * 0.02);
        double total = p.getPrecio() + impuesto;
        System.out.println("Impuestos Físico [" + p.getNombre() + "] -> Impuesto: $" + impuesto + " | Total: $" + total);
    }

    @Override
    public void visit(ProductoDigital p) {
        double impuesto = p.getPrecio() * 0.19;
        double total = p.getPrecio() + impuesto;
        System.out.println("Impuestos Digital [" + p.getNombre() + "] -> Impuesto: $" + impuesto + " | Total: $" + total);
    }
}
