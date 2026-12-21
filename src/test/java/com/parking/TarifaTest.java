package com.parking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.*;

@Tag("tarifa")
class TarifaTest {

    @Test
    @Tag("lenta")
    @Timeout(5)
    void laTarifaNuncaSuperaElMaximoNiBajaDeCero() {
        for (int minutos = 0; minutos <= 1000000; minutos++) {
            double importe = Tarifa.calcular(minutos);
            assertTrue(importe >= 0 && importe <= Tarifa.MAXIMO_DIARIO,
                    "Importe fuera de rango para " + minutos + " minutos");
        }
    }


    @Test
    @DisplayName("Hasta 10 minutos la estancia es gratuita")
    void gratisHastaElLimite() {
        assertEquals(0.0, Tarifa.calcular(10), 0.001);
    }

    @Test
    @DisplayName("El minuto 11 es el primero que se cobra")
    void primerMinutoDeCobro() {
        assertEquals(0.33, Tarifa.calcular(11), 0.001);
    }

    @Test
    void cobraPorMinutoEnTramoNormal() {
        assertEquals(3.0, Tarifa.calcular(100), 0.001);
    }

    @Test
    void llegaAlMaximoDiarioA600Minutos() {
        assertEquals(18.0, Tarifa.calcular(600), 0.001);
    }

    @Test
    void justoAntesDelMaximoSeCobraElImporteExacto() {
        assertEquals(17.97, Tarifa.calcular(599), 0.001);
    }

    @Test
    void nuncaSuperaElMaximoDiario() {
        assertEquals(18.0, Tarifa.calcular(601), 0.001);
        assertEquals(18.0, Tarifa.calcular(Integer.MAX_VALUE), 0.001);
    }

    @Test
    void minutosNegativosSeRechazanConMensaje() {
        String mensaje = null;

        try {
            Tarifa.calcular(-1);
        } catch (IllegalArgumentException e) {
            mensaje = e.getMessage();
        }

        assertEquals("Los minutos no pueden ser negativos", mensaje);
    }

    @Test
    void unaMotoPagaLaMitad() {
        assertEquals(1.5, Tarifa.calcular(100, true), 0.001);
    }
}