package com.parking;

import java.util.ArrayList;

public class Aparcamiento {

    private int capacidad;
    private ArrayList<String> matriculas = new ArrayList<>();
    private double recaudacion = 0;



    public Aparcamiento(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
    }

    public void entrar(String matricula) {
        String m = normalizar(matricula);
        if (matriculas.contains(m)) {
            throw new IllegalStateException("El vehículo ya está dentro: " + m);
        }
        if (matriculas.size() >= capacidad) {
            throw new IllegalStateException("Aparcamiento completo");
        }
        matriculas.add(m);
    }

    public double salir(String matricula, int minutos) {
        String m = normalizar(matricula);
        comprobarQueEstaDentro(m);
        double importe = Tarifa.calcular(minutos);
        matriculas.remove(m);
        recaudacion = recaudacion + importe;
        return importe;
    }

    private void comprobarQueEstaDentro(String m) {
        if (!matriculas.contains(m)) {
            throw new IllegalStateException("El vehículo no está dentro: " + m);
        }
    }

    public int plazasLibres() {
        return capacidad - matriculas.size();
    }

    public boolean estaCompleto() {
        return plazasLibres() == 0;
    }

    public boolean contiene(String matricula) {
        return matriculas.contains(normalizar(matricula));
    }

    private static String normalizar(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("La matrícula es obligatoria");
        }
        return matricula.trim().toUpperCase();
    }

    public double recaudacion() {
        return recaudacion;
    }
}