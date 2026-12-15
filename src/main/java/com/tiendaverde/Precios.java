package com.tiendaverde;


public final class Precios {


    public static final double IVA_GENERAL = 0.21;


    private Precios() { }


    /** Devuelve el precio con el IVA general (21 %) aplicado. */
    public static double conIva(double base) {
        if (base < 0) {
            throw new IllegalArgumentException("La base no puede ser negativa");
        }
        return base * (1 + IVA_GENERAL);
    }
}
