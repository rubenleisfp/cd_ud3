package com.tiendaverde;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarritoTest {

    private Carrito carrito;

    @BeforeEach
    void crearCarrito() {
        carrito = new Carrito();
    }

    @Test
    @DisplayName("Un carrito nuevo está vacío y su total es 0")
    void carritoNuevoEstaVacio() {
        assertTrue(carrito.estaVacio());
        assertEquals(0, carrito.numeroLineas());
        assertEquals(0.0, carrito.total(), 0.001);
    }

    @Test
    void agregarUnaLineaAumentaElNumeroDeLineas() {
        carrito.agregar("Manzanas ecológicas", 2.50, 3);

        assertEquals(1, carrito.numeroLineas());
        assertFalse(carrito.estaVacio());
    }

    @Test
    void totalSumaPrecioPorCantidadDeCadaLinea() {
        carrito.agregar("Manzanas ecológicas", 2.50, 3);
        carrito.agregar("Pan integral", 1.80, 1);

        assertEquals(9.30, carrito.total(), 0.001);
    }

    @Test
    void agregarConCantidadCeroSeRechazaYNoModificaElCarrito() {
        boolean excepcionProducida = false;

        try {
            carrito.agregar("Pan integral", 1.80, 0);
        } catch (IllegalArgumentException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida);
        assertTrue(carrito.estaVacio());
    }
}