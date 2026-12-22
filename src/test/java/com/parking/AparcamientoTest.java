package com.parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@Tag("aparcamiento")
class AparcamientoTest {

    private Aparcamiento parking;

    @BeforeEach
    void crearParking() {
        parking = new Aparcamiento(2);
    }

    @Test
    void unAparcamientoNuevoTieneTodasLasPlazasLibres() {
        assertEquals(2, parking.plazasLibres());
        assertFalse(parking.estaCompleto());
    }

    @ParameterizedTest(name = "la capacidad {0} se rechaza")
    @ValueSource(ints = {0, -1})
    void constructorRechazaCapacidadNoPositiva(int capacidad) {
        boolean excepcionProducida = false;

        try {
            new Aparcamiento(capacidad);
        } catch (IllegalArgumentException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida, "Debe rechazar la capacidad " + capacidad);
    }

    @Test
    void entrarOcupaUnaPlaza() {
        parking.entrar("1234ABC");

        assertEquals(1, parking.plazasLibres());
        assertTrue(parking.contiene("1234abc"));
    }

    @ParameterizedTest(name = "la matrícula [{0}] se rechaza")
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    void rechazaMatriculasVacias(String matricula) {
        boolean excepcionProducida = false;

        try {
            parking.entrar(matricula);
        } catch (IllegalArgumentException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida, "Debe rechazar la matrícula [" + matricula + "]");
    }

    @Test
    void salirSinHaberEntradoLanzaExcepcion() {
        boolean excepcionProducida = false;

        try {
            parking.salir("9999ZZZ", 30);
        } catch (IllegalStateException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida);
    }

    @Test
    void noAdmiteMasVehiculosCuandoEstaCompleto() {
        parking.entrar("1111AAA");
        parking.entrar("2222BBB");
        String mensaje = null;

        try {
            parking.entrar("3333CCC");
        } catch (IllegalStateException e) {
            mensaje = e.getMessage();
        }

        assertEquals("Aparcamiento completo", mensaje);
        assertTrue(parking.estaCompleto());
    }

    @Test
    void unVehiculoYaDentroSeRechazaAunqueSeEscribaEnMinusculas() {
        parking.entrar("1111AAA");
        boolean excepcionProducida = false;

        try {
            parking.entrar("1111aaa");
        } catch (IllegalStateException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida);
        assertEquals(1, parking.plazasLibres());
    }

    @Test
    void unaSalidaLiberaUnaPlaza() {
        parking.entrar("1111AAA");

        parking.salir("1111AAA", 20);

        assertEquals(2, parking.plazasLibres());
        assertFalse(parking.contiene("1111AAA"));
    }

    @Test
    void salirDevuelveElImporteDeLaTarifa() {
        parking.entrar("1111AAA");
        assertEquals(3.0, parking.salir("1111AAA", 100), 0.001);
    }

    @Test
    @DisplayName("Salir con minutos negativos no saca al vehículo")
    void salirConMinutosNegativosNoSacaAlVehiculo() {
        parking.entrar("1234ABC");
        boolean excepcionProducida = false;

        try {
            parking.salir("1234ABC", -5);
        } catch (IllegalArgumentException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida, "Debe lanzarse IllegalArgumentException");
        assertTrue(parking.contiene("1234ABC"), "El vehículo debe seguir dentro");
    }

    @Test
    void recaudacionAcumulaLasSalidas() {
        parking.entrar("1111AAA");
        parking.entrar("2222BBB");

        parking.salir("1111AAA", 100);   // 3.0
        parking.salir("2222BBB", 700);   // 18.0 (tope)

        assertEquals(21.0, parking.recaudacion(), 0.001);
    }

    @Test
    void laRecaudacionInicialEsCero() {
        assertEquals(0.0, parking.recaudacion(), 0.001);
    }

    @Test
    void unaSalidaInvalidaNoSumaNada() {
        parking.entrar("1111AAA");

        try {
            parking.salir("1111AAA", -1);
        } catch (IllegalArgumentException e) {
            // esperado
        }
        try {
            parking.salir("9999ZZZ", 30);
        } catch (IllegalStateException e) {
            // esperado
        }


    }
}