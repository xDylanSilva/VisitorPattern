package com.products;

import com.visitors.Visitor;

public interface Producto {
    String getNombre();
    double getPrecio();
    void accept(Visitor v);
}
