package org.example.controller;

import java.awt.*;
import java.util.Random;

public class Circulo implements Runnable {

    private int x, y, radio;
    private boolean activo = true;
    private Espacio espacio;

    public Circulo(Espacio espacio) {
        this.espacio = espacio;
        Random r = new Random();
        this.radio = 15 + r.nextInt(20);
        this.x = r.nextInt(450);
        this.y = 0;
    }

    public void mover() {
        y += 3;
        if (y > 500) {
            activo = false;
        }
    }

    public boolean contiene(int mx, int my) {
        int dx = mx - x;
        int dy = my - y;
        return dx * dx + dy * dy <= radio * radio;
    }

    public void eliminar() {
        activo = false;
        espacio.incrementarPuntos();
    }

    public boolean isActivo() {
        return activo;
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x - radio, y - radio, radio * 2, radio * 2);
    }

    @Override
    public void run() {
        while (activo) {
            mover();
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

