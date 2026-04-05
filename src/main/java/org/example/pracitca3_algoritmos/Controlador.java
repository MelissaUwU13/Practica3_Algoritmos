package org.example.pracitca3_algoritmos;

import java.util.ArrayList;

public class Controlador {
    private ArrayList<TheDiceGame> estaciones;
    private int contadorPersonas = 0;

    public Controlador(int numEstaciones, int capacidadCola) {
        estaciones = new ArrayList<>();

        for (int i = 0; i < numEstaciones; i++) {
            estaciones.add(new TheDiceGame(capacidadCola));
        }

        // llenar la primera cola con personas
        for (int i = 0; i < 10; i++) {
            estaciones.get(0).getColaEntrada().insertar(new Jugador(contadorPersonas++));
        }
    }

    public void jugarTurno() {

        for (TheDiceGame e : estaciones) {
            e.lanzarDado();
        }

        for (TheDiceGame e : estaciones) {
            e.procesar();
        }

        for (int i = 0; i < estaciones.size() - 1; i++) {
            TheDiceGame actual = estaciones.get(i);
            TheDiceGame siguiente = estaciones.get(i + 1);

            while (actual.getColaSalida().getInicio() != -1) {
                siguiente.getColaEntrada().insertar(
                        actual.getColaSalida().eliminar()
                );
            }
        }

        TheDiceGame ultima = estaciones.get(estaciones.size() - 1);
        while (ultima.getColaSalida().getInicio() != -1) {
            ultima.getColaSalida().eliminar();
        }
    }

    public ArrayList<TheDiceGame> getEstaciones() {
        return estaciones;
    }
}
