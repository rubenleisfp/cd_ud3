package com.parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class AparcamientoTest {

    private Aparcamiento parking;

    @BeforeEach
    void crearParking() {
        parking = new Aparcamiento(2);
    }

    @Test
    void unAparcamientoNuevoTieneTodasLasPlazasLibres() {
        fail();
    }

    @Test
    void entrarOcupaUnaPlaza() {
        fail();
    }

    @ParameterizedTest(name = "la matrícula [{0}] se rechaza")
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    void rechazaMatriculasVacias(String matricula) {
        fail();
    }

    @Test
    void salirSinHaberEntradoLanzaExcepcion() {
        fail();
    }

    @Test
    void noAdmiteMasVehiculosCuandoEstaCompleto() {
        fail();
    }

    @Test
    void unVehiculoYaDentroSeRechazaAunqueSeEscribaEnMinusculas() {
        fail();
    }

    @Test
    void unaSalidaLiberaUnaPlaza() {
        fail();
    }

    @Test
    void salirDevuelveElImporteDeLaTarifa() {
        fail();
    }

    @Test
    @DisplayName("Salir con minutos negativos no saca al vehículo")
    void salirConMinutosNegativosNoSacaAlVehiculo() {
        fail();
    }
}