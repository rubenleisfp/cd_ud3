package com.parking;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class TarifaParametrizadaTest {

    @ParameterizedTest(name = "{0} min -> {1} €")
    @CsvSource({
        "0,    0.0",
        "1,    0.0",
        "10,   0.0",
        "11,   0.33",
        "12,   0.36",
        "100,  3.0",
        "599,  17.97",
        "600,  18.0",
        "601,  18.0",
        "1440, 18.0"
    })
    void tarifaSegunMinutos(int minutos, double esperado) {
        assertEquals(esperado, Tarifa.calcular(minutos), 0.001);
    }

    @ParameterizedTest(name = "{0} minutos es inválido")
    @ValueSource(ints = {-1, -60, Integer.MIN_VALUE})
    void minutosNegativosSeRechazan(int minutos) {
        boolean excepcionProducida = false;

        try {
            Tarifa.calcular(minutos);
        } catch (IllegalArgumentException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida, "Debe rechazar " + minutos + " minutos");
    }

    @ParameterizedTest(name = "{0} min, moto={1} -> {2} €")
    @CsvSource({
        "10,  true,  0.0",
        "100, false, 3.0",
        "100, true,  1.5",
        "600, false, 18.0",
        "600, true,  9.0",
        "1440, true, 9.0"
    })
    void tarifaSegunTipoDeVehiculo(int minutos, boolean esMoto, double esperado) {
        assertEquals(esperado, Tarifa.calcular(minutos, esMoto), 0.001);
    }
}