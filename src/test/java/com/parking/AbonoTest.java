package com.parking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class AbonoTest {

    private boolean crearLanzaExcepcion(String matricula, int meses) {
        try {
            new Abono(matricula, meses);
        } catch (IllegalArgumentException e) {
            return true;
        }
        return false;
    }

    @ParameterizedTest(name = "{0} meses -> {1} €")
    @CsvSource({"1,40.0", "5,200.0", "6,216.0", "11,396.0", "12,384.0", "24,768.0"})
    void precioSegunMeses(int meses, double esperado) {
        assertEquals(esperado, new Abono("1234ABC", meses).precio(), 0.001);
    }

    @ParameterizedTest(name = "{0} meses es inválido")
    @ValueSource(ints = {0, -1, 25, 100})
    void mesesFueraDeRangoSeRechazan(int meses) {
        assertTrue(crearLanzaExcepcion("1234ABC", meses));
    }

    @ParameterizedTest(name = "la matrícula [{0}] es inválida")
    @NullAndEmptySource
    @ValueSource(strings = "  ")
    void laMatriculaEsObligatoria(String matricula) {
        assertTrue(crearLanzaExcepcion(matricula, 1));
    }

    @Test
    void laMatriculaSeNormaliza() {
        assertEquals("1234ABC", new Abono("  1234abc ", 1).matricula());
    }

    @Test
    void renovarSumaMeses() {
        Abono abono = new Abono("1234ABC", 6);
        abono.renovar(6);
        assertEquals(12, abono.meses());
    }

    @Test
    void renovarHastaElMaximoExactoEsValido() {
        Abono abono = new Abono("1234ABC", 20);
        abono.renovar(4);
        assertEquals(24, abono.meses());
    }

    @Test
    void renovarSuperandoElMaximoSeRechazaYNoCambiaElAbono() {
        Abono abono = new Abono("1234ABC", 20);
        boolean excepcionProducida = false;

        try {
            abono.renovar(5);
        } catch (IllegalStateException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida, "Debe lanzarse IllegalStateException");
        assertEquals(20, abono.meses(), "El abono no debe cambiar");
    }

    @ParameterizedTest(name = "renovar {0} meses es inválido")
    @ValueSource(ints = {0, -3})
    void renovarConMesesNoPositivosSeRechaza(int extra) {
        Abono abono = new Abono("1234ABC", 6);
        boolean excepcionProducida = false;

        try {
            abono.renovar(extra);
        } catch (IllegalArgumentException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida);
        assertEquals(6, abono.meses());
    }
}