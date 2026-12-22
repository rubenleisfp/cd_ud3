package com.parking;

import java.util.Random;

public class GeneradorTickets {

    private Random azar;

    public GeneradorTickets(Random azar) {
        this.azar = azar;
    }

    public int siguiente() {
        return azar.nextInt(3);   // devuelve 0, 1 o 2
    }
}
