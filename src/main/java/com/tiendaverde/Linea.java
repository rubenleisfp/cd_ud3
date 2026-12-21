package com.tiendaverde;

public class Linea {

    private String producto;
    private double precioUnitario;
    private int cantidad;


    public Linea(String producto, double precioUnitario, int cantidad) {
        this.producto = producto;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
    }

    double subtotal() { return precioUnitario * cantidad; }
}
