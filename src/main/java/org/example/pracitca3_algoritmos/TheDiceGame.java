package org.example.pracitca3_algoritmos;

import java.util.ArrayList;

public class TheDiceGame {
    private ArrayList<Jugador> jugadores;

    //cambiar nombres
    private ArrayList<Integer> troughput;
    private ArrayList<Integer> numberInSystem;

    private int turnos;
    private int procesados;
    private int enSistema;

    public TheDiceGame() {
        reiniciar();
    }

    public void reiniciar() {
        jugadores = new ArrayList<>();
        turnos = 0;
        procesados = 0;

        //cambiar nombres
        troughput = new ArrayList<>();
        numberInSystem = new ArrayList<>();
        numberInSystem.add(36);

        enSistema = 36;

        //creamos los jugadores
        iniciarJugadores();
        agregarMonedas();
    }


    public void iniciarJugadores() {
        for (int i = 0; i < 10; i++) {
            jugadores.add(new Jugador());
        }
    }

    public void agregarMonedas() {
        //Los primeros 9 jugadores reciben 4 monedas cada uno (total 36 monedas)
        for (int i = 0; i < jugadores.size() - 1; i++) {
            jugadores.get(i).ingresarMonedas(4, false);
        }
    }




    //MODIFICAR
    public void tirar() {
        if (JuegoTerminado()) return;
        for (Jugador p : jugadores) {
            p.tirarDado();
            p.addRollHistory(p.getPersonasQuePuedeProcesar());
        }
    }


    //MODIFICAR
    public void mover() {
        if (JuegoTerminado()) return;

        for (int i = jugadores.size() - 2; i >= 0; i--) {
            passDices(i);
        }

        Jugador primero = jugadores.get(0);
        int capacidad = primero.getPersonasQuePuedeProcesar();
        primero.ingresarMonedas(capacidad, true);
        enSistema += capacidad;


        turnos++;
        numberInSystem.add(enSistema);
    }




    public void passDices(int i) {
        Jugador emisor = jugadores.get(i);
        Jugador receptor = jugadores.get(i + 1);

        int capacidad = receptor.getPersonasQuePuedeProcesar(); // 🔥 cambio clave
        int movedPeople = 0;

        // mover según capacidad del RECEPTOR
        for (int j = 0; j < capacidad; j++) {
            if (!emisor.getColaProcesamiento().colaVacia()) {
                receptor.recibirMonedas(emisor.eliminarMonedas());
                movedPeople++;
            }
        }

        // salida del sistema
        if (i == jugadores.size() - 2) {
            procesados += movedPeople;
            enSistema -= movedPeople;
            troughput.add(procesados);
        }

        emisor.addMoveHistory(movedPeople);
    }





    public boolean JuegoTerminado() {
        return turnos == 20;
    }

    //GETTERS
    public ArrayList<Jugador> getPlayers() {
        return jugadores;
    }





    //CAMBIAR NOMBRES
    public ArrayList<Integer> getTroughput() {
        return troughput;
    }

    public ArrayList<Integer> getNumberInSystem() {
        return numberInSystem;
    }

    public int getTurnos() {
        return turnos;
    }
}