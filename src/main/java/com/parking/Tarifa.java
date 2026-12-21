package com.parking;

public class Tarifa {

    public static final double PRECIO_MINUTO = 0.03;
    public static final double MAXIMO_DIARIO = 18.0;
    public static final int MINUTOS_GRATIS = 10;

    public static double calcular(int minutos) {
        if (minutos < 0) {
            throw new IllegalArgumentException("Los minutos no pueden ser negativos");
        }
        if (minutos <= MINUTOS_GRATIS) {
            return 0.0;
        }
        double importe = minutos * PRECIO_MINUTO;
        if (importe > MAXIMO_DIARIO) {
            return MAXIMO_DIARIO;
        }
        return importe;
    }

    public static double calcular(int minutos, boolean esMoto) {
        double importe = calcular(minutos);
        if (esMoto) {
            return importe / 2;
        }
        return importe;
    }
}