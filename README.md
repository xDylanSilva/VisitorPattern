# Sistema de Facturación - Patrón de Diseño Visitor

Este proyecto implementa la refactorización de un sistema de facturación, aplicando el patrón de diseño **Visitor** para separar los algoritmos de los objetos sobre los que operan[cite: 1]. La solución permite que las clases de productos permanezcan cerradas a modificaciones pero abiertas a nuevas funcionalidades[cite: 1].

## 1. Estrategia de Desacople

Para garantizar un mantenimiento sencillo y seguir los principios de diseño orientado a objetos, el código se ha organizado en dos paquetes principales que separan las responsabilidades de estado y comportamiento[cite: 1]:

*   **Paquete `products`**: Contiene la interfaz `Producto` y sus implementaciones concretas (`ProductoFisico`, `ProductoDigital`)[cite: 1]. Estas clases actúan como contenedores de datos y solo exponen el método `accept(Visitor v)` para permitir la entrada de operaciones externas[cite: 1].
*   **Paquete `visitors`**: Contiene la interfaz `Visitor` y todas las operaciones concretas: `ImpuestoVisitor`, `ReporteVisitor` y `DescuentoVisitor`[cite: 1]. Toda la lógica de negocio reside exclusivamente aquí, evitando que los productos conozcan los detalles de los cálculos[cite: 1].

## 2. Implementación Técnica

### Mecánica del Patrón
El sistema utiliza el mecanismo de **Doble Despacho**[cite: 1]:
1.  El cliente llama a `producto.accept(visitor)`.
2.  El producto responde llamando a `visitor.visit(this)`, enviándose a sí mismo como argumento.
3.  El visitante ejecuta la lógica específica basándose en el tipo exacto de producto recibido.

### Detalle de Visitantes
*   **ImpuestoVisitor**: Calcula el IVA del 19% para todos los productos[cite: 1]. En el caso de productos físicos, añade un recargo del 2% sobre el costo de envío[cite: 1].
*   **DescuentoVisitor**: Centraliza las políticas comerciales, aplicando un 5% a productos físicos y un 10% a productos digitales[cite: 1].
*   **ReporteVisitor**: Genera una salida en consola con el estado completo de cada objeto, incluyendo campos específicos como la licencia o el peso[cite: 1].

## 3. Requisitos y Ejecución
*   **Lenguaje**: Java[cite: 1].
*   **Entorno**: Compatible con Eclipse, IntelliJ o cualquier IDE estándar de Java[cite: 1].
*   **Pruebas**: La clase `Main` instancia una lista mixta de productos y demuestra el recorrido de cada visitante de forma independiente[cite: 1].

---
**Institución:** Universidad Distrital Francisco José de Caldas[cite: 1]  
**Asignatura:** Modelos de Programación[cite: 1]  
**Fecha:** Abril de 2026[cite: 1]