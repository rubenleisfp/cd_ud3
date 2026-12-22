package com.parking;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GeneradorTicketsTest {

    @RepeatedTest(30)
    void devuelveElNumeroQueDaElAzar() {
        Random azar = mock(Random.class);
        when(azar.nextInt(3)).thenReturn(2);
        GeneradorTickets generador = new GeneradorTickets(azar);

        assertEquals(2, generador.siguiente());
        verify(azar).nextInt(3);
    }

    @Test
    void devuelveLosNumerosEnElOrdenDelAzar() {
        Random azar = mock(Random.class);
        when(azar.nextInt(3)).thenReturn(0, 1, 2);
        GeneradorTickets generador = new GeneradorTickets(azar);

        assertEquals(0, generador.siguiente());
        assertEquals(1, generador.siguiente());
        assertEquals(2, generador.siguiente());
    }
}