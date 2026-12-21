package com.tiendaverde;

import java.util.ArrayList;
import java.util.List;

public class Carrito {

    private final List<Linea> lineas = new ArrayList<>();

    public void agregar(String producto, double precioUnitario, int cantidad) {
        if (producto == null || producto.isBlank()) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }
        if (precioUnitario < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        lineas.add(new Linea(producto, precioUnitario, cantidad));
    }


    public int numeroLineas() { return lineas.size(); }


    public boolean estaVacio() { return lineas.isEmpty(); }


    public double subtotal() {
        double suma = 0;
        for (Linea linea : lineas) {
            suma += linea.subtotal();
        }
        return suma;
    }


    public double total() { return subtotal(); }
}