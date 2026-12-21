package com.parking;

public class Abono {

    public static final double PRECIO_MES = 40.0;
    public static final int MESES_MAXIMOS = 24;

    private String matricula;
    private int meses;

    public Abono(String matricula, int meses) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("La matrícula es obligatoria");
        }
        if (meses <= 0 || meses > MESES_MAXIMOS) {
            throw new IllegalArgumentException("Los meses deben estar entre 1 y 24");
        }
        this.matricula = matricula.trim().toUpperCase();
        this.meses = meses;
    }

    public String matricula() { return matricula; }

    public int meses() { return meses; }

    public double precio() {
        double total = PRECIO_MES * meses;
        if (meses >= 12) {
            return total * 0.80;
        }
        if (meses >= 6) {
            return total * 0.90;
        }
        return total;
    }

    public void renovar(int extra) {
        if (extra <= 0) {
            throw new IllegalArgumentException("Los meses a añadir deben ser positivos");
        }
        if (meses + extra > MESES_MAXIMOS) {
            throw new IllegalStateException("No se puede superar 24 meses");
        }
        meses = meses + extra;
    }
}