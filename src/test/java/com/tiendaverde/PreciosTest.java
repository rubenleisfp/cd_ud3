package com.tiendaverde;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


class PreciosTest {


    @Test
    @DisplayName("conIva aplica el 21 % a una base positiva")
    void conIvaAplicaElVeintiunoPorCiento() {
        // Arrange
        double base = 100.0;


        // Act
        double resultado = Precios.conIva(base);


        // Assert
        assertEquals(121.0, resultado, 0.001);
    }


    @Test
    void conIvaDeCeroEsCero() {
        assertEquals(0.0, Precios.conIva(0.0), 0.001);
    }


    @Test
    void conIvaRechazaBasesNegativas() {
        assertThrows(IllegalArgumentException.class, () -> Precios.conIva(-0.01));
    }
}
