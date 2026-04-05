package org.example.pracitca3_algoritmos;

import java.util.Random;

public class TheDiceGame {
    private int capacidad;
    private ColaSimple<Jugador> colaEntrada;
    private ColaSimple<Jugador> colaSalida;

    public TheDiceGame(int capacidadCola) {
        colaEntrada = new ColaSimple<>(capacidadCola);
        colaSalida = new ColaSimple<>(capacidadCola);
    }

    public void lanzarDado() {
        Random r = new Random();
        capacidad = r.nextInt(6) + 1;
    }

    public void procesar() {
        int procesadas = 0;

        while (procesadas < capacidad && colaEntrada.getInicio() != -1) {
            Jugador p = colaEntrada.eliminar();
            colaSalida.insertar(p);
            procesadas++;
        }
    }

    public ColaSimple<Jugador> getColaEntrada() {
        return colaEntrada;
    }

    public ColaSimple<Jugador> getColaSalida() {
        return colaSalida;
    }

    public int getCapacidad() {
        return capacidad;
    }
}
