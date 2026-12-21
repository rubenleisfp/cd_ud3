package com.parking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TarifaPrimerTest {

    @Test
    void diezMinutosSonGratis() {
        assertEquals(0.0, Tarifa.calcular(10), 0.001);
    }
}