package com.visitors;

import com.products.ProductoDigital;
import com.products.ProductoFisico;

public interface Visitor {
    void visit(ProductoFisico p);
    void visit(ProductoDigital p);
}
