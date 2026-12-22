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

    @Test
    void cobroCorrectoDevuelveTrueYEnviaElSms() {
        when(pasarela.cobrar("1234ABC", 18.0)).thenReturn(true);

        boolean resultado = gestor.cobrarSalida("1234ABC", 700, "600123456");

        assertTrue(resultado);
        verify(pasarela).cobrar("1234ABC", 18.0);
        verify(sms).enviar(eq("600123456"), contains("18.0"));
    }

    @Test
    void cobroRechazadoDevuelveFalseYNoEnviaSms() {
        when(pasarela.cobrar("1234ABC", 18.0)).thenReturn(false);

        boolean resultado = gestor.cobrarSalida("1234ABC", 700, "600123456");

        assertFalse(resultado);
        verifyNoInteractions(sms);
    }

    @Test
    void minutosNegativosSeRechazanSinLlamarAServicios() {
        boolean excepcionProducida = false;

        try {
            gestor.cobrarSalida("1234ABC", -5, "600123456");
        } catch (IllegalArgumentException e) {
            excepcionProducida = true;
        }

        assertTrue(excepcionProducida, "Debe lanzarse IllegalArgumentException");
        verifyNoInteractions(pasarela, sms);
    }

    @Test
    void siElSmsFallaElCobroSigueSiendoCorrecto() {
        when(pasarela.cobrar("1234ABC", 18.0)).thenReturn(true);
        doThrow(new IllegalStateException("Sin cobertura"))
                .when(sms).enviar(anyString(), anyString());

        boolean resultado = gestor.cobrarSalida("1234ABC", 700, "600123456");

        assertTrue(resultado);
        verify(pasarela).cobrar("1234ABC", 18.0);
    }

    @Test
    void siLaPasarelaSeCaeLaExcepcionSePropagaYNoSeEnviaSms() {
        when(pasarela.cobrar(anyString(), anyDouble()))
                .thenThrow(new IllegalStateException("Banco caído"));
        String mensaje = null;

        try {
            gestor.cobrarSalida("1234ABC", 700, "600123456");
        } catch (IllegalStateException e) {
            mensaje = e.getMessage();
        }

        assertEquals("Banco caído", mensaje);
        verifyNoInteractions(sms);
    }
    @Test
    void cobroConComodines() {
        when(pasarela.cobrar(eq("1234ABC"), anyDouble())).thenReturn(true);

        boolean resultado = gestor.cobrarSalida("1234ABC", 700, "600123456");

        assertTrue(resultado);
        verify(sms).enviar(eq("600123456"), anyString());
    }

    @Test
    void elSmsIncluyeLaPalabraEuros() {
        when(pasarela.cobrar(anyString(), anyDouble())).thenReturn(true);

        gestor.cobrarSalida("1234ABC", 700, "600123456");

        verify(sms).enviar(anyString(), contains("euros"));
    }

    @Test
    void nuncaSeCobraALaMatriculaAjena() {
        when(pasarela.cobrar(anyString(), anyDouble())).thenReturn(true);

        gestor.cobrarSalida("1234ABC", 700, "600123456");

        verify(pasarela, never()).cobrar(eq("9999ZZZ"), anyDouble());
    }

    @Test
    void siCobraALaPrimeraSoloLlamaUnaVezYEnviaUnSms() {
        when(pasarela.cobrar("1234ABC", 18.0)).thenReturn(true);

        boolean resultado = gestor.cobrarSalida("1234ABC", 700, "600123456");

        assertTrue(resultado);
        verify(pasarela, times(1)).cobrar("1234ABC", 18.0);
        verify(sms, times(1)).enviar(eq("600123456"), anyString());
    }

    @Test
    void siRechazaDosVecesYCobraALaTerceraEnviaUnSolSms() {
        when(pasarela.cobrar("1234ABC", 18.0)).thenReturn(false, false, true);

        boolean resultado = gestor.cobrarSalida("1234ABC", 700, "600123456");

        assertTrue(resultado);
        verify(pasarela, times(3)).cobrar("1234ABC", 18.0);
        verify(sms, times(1)).enviar(eq("600123456"), anyString());
    }

    @Test
    void siRechazaSiempreHaceTresIntentosYNoEnviaSms() {
        when(pasarela.cobrar("1234ABC", 18.0)).thenReturn(false);

        boolean resultado = gestor.cobrarSalida("1234ABC", 700, "600123456");

        assertFalse(resultado);
        verify(pasarela, times(3)).cobrar("1234ABC", 18.0);
        verifyNoInteractions(sms);
    }

}