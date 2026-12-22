package com.parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GestorSalidasTest {

    private PasarelaPago pasarela;
    private ServicioSms sms;
    private GestorSalidas gestor;

    @BeforeEach
    void preparar() {
        pasarela = mock(PasarelaPago.class);
        sms = mock(ServicioSms.class);
        gestor = new GestorSalidas(pasarela, sms);
    }

    @Test
    void estanciaGratuitaNoCobraNiAvisa() {
        boolean resultado = gestor.cobrarSalida("1234ABC", 10, "600123456");

        assertTrue(resultado);
        verifyNoInteractions(pasarela, sms);
    }
}