package com;

import java.util.ArrayList;
import java.util.List;

import com.products.Producto;
import com.products.ProductoDigital;
import com.products.ProductoFisico;
import com.visitors.DescuentoVisitor;
import com.visitors.ImpuestoVisitor;
import com.visitors.ReporteVisitor;
import com.visitors.Visitor;

public class Main {
    public static void main(String[] args) {
        List<Producto> productos = new ArrayList<>();
        
        productos.add(new ProductoFisico("Monitor 24 pulgadas", 1500000, 3.5, 25000));
        productos.add(new ProductoFisico("Teclado Mecánico", 350000, 1.2, 12000));
        productos.add(new ProductoDigital("Licencia IDE", 400000, "IDE-PRO-2026", 365));
        productos.add(new ProductoDigital("Suscripción Nube", 120000, "CLOUD-B-99", 30));

        Visitor reporteVisitor = new ReporteVisitor();
        Visitor impuestoVisitor = new ImpuestoVisitor();
        Visitor descuentoVisitor = new DescuentoVisitor();

        System.out.println("========== REPORTE DE PRODUCTOS ==========");
        for (Producto p : productos) {
            p.accept(reporteVisitor);
        }

        System.out.println("\n========== CÁLCULO DE IMPUESTOS ==========");
        for (Producto p : productos) {
            p.accept(impuestoVisitor);
        }

        System.out.println("\n========== APLICACIÓN DE DESCUENTOS ==========");
        for (Producto p : productos) {
            p.accept(descuentoVisitor);
        }
    }
}