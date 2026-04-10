package org.example.controller;

import java.util.ArrayList;
import java.util.List;

public class Espacio {
    private List<Circulo> circulos = new ArrayList<>();
    private int puntos = 0;

    public synchronized void agregarCirculo(Circulo c) {
        circulos.add(c);
    }

    public synchronized List<Circulo> getCirculos() {
        return circulos;
    }

    public synchronized void limpiarInactivos() {
        circulos.removeIf(c -> !c.isActivo());
    }

    public synchronized void incrementarPuntos() {
        puntos++;
    }

    public int getPuntos() {
        return puntos;
    }
}

