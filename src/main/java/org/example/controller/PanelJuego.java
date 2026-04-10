package org.example.controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;



public class PanelJuego extends JPanel {

    private Espacio espacio;

    public PanelJuego(Espacio espacio) {
        this.espacio = espacio;
        setBackground(Color.black);

        iniciarEventos();
        iniciarJuego();
    }

    private void iniciarEventos() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                java.util.List<Circulo> copia;

                synchronized (espacio) {
                    copia = new java.util.ArrayList<>(espacio.getCirculos());
                }

                for (Circulo c : copia) {
                    if (c.contiene(e.getX(), e.getY())) {
                        c.eliminar();
                    }
                }
            }
        });
    }

    private void iniciarJuego() {

        new Thread(() -> {
            for (int i = 0; i < 20; i++) {
                Circulo c = new Circulo(espacio);
                espacio.agregarCirculo(c);

                new Thread(c).start();

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();

        new Thread(() -> {
            while (true) {
                espacio.limpiarInactivos();
                repaint();

                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        java.util.List<Circulo> copia;

        synchronized (espacio) {
            copia = new java.util.ArrayList<>(espacio.getCirculos());
        }

        for (Circulo c : copia) {
            c.dibujar(g);
        }

        g.setColor(Color.red);
        g.drawString("Puntos: " + espacio.getPuntos(), 10, 20);
    }
}

