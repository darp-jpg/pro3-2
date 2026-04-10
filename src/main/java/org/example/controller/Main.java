package org.example.controller;

import javax.swing.*;
public class Main {
 public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {
        Espacio espacio = new Espacio();
        PanelJuego panel = new PanelJuego(espacio);

        JFrame ventana = new JFrame("Juego de Círculos");
        ventana.setSize(500, 500);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.add(panel);
        ventana.setVisible(true);
    });
}
}


