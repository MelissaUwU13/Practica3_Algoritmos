package org.example.pracitca3_algoritmos;

import java.util.ArrayList;

public class TheDiceGame {
    private ArrayList<Jugador> jugadores;
    private ArrayList<Integer> troughput;
    private ArrayList<Integer> NumeroSistema;
    private ArrayList<ArrayList<Integer>> ActividadHistorial;
    private int turnos;
    private int procesados;
    private int enSistema;

    public TheDiceGame() {
        reiniciar();
        ActividadHistorial = new ArrayList<>();
    }

    public void reiniciar() {
        jugadores = new ArrayList<>();
        turnos = 0;
        procesados = 0;

        troughput = new ArrayList<>();
        NumeroSistema = new ArrayList<>();
        NumeroSistema.add(36);
        ActividadHistorial = new ArrayList<>();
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

    //tirar el dado
    public void tirar() {
        if (JuegoTerminado()) return;

        for (Jugador p : jugadores) {
            p.tirarDado();
            p.addTirarHistorial(p.getPersonasQuePuedeProcesar());
        }
    }


    //Mover las monedas de los jugadores
    public void mover() {
        if (JuegoTerminado()) return;

        for (int i = jugadores.size() - 2; i >= 0; i--) {
            movimientoDados(i);
        }

        Jugador primero = jugadores.get(0);
        int capacidad = primero.getPersonasQuePuedeProcesar();
        primero.ingresarMonedas(capacidad, true);
        primero.addMoverHistorial(capacidad);
        enSistema += capacidad;

        ArrayList<Integer> snapshot = new ArrayList<>();
        for (Jugador j : jugadores) {
            snapshot.add(j.getColaProcesamiento().getTamano());
        }
        ActividadHistorial.add(snapshot);

        turnos++;
        NumeroSistema.add(enSistema);
    }


    public void movimientoDados(int i) {
        Jugador emisor = jugadores.get(i);
        Jugador receptor = jugadores.get(i + 1);
        int capacidad = receptor.getPersonasQuePuedeProcesar(); // usa capacidad del receptor
        int monedasMovidas = 0;

        for (int j = 0; j < capacidad; j++) {
            if (!emisor.getColaProcesamiento().colaVacia()) {
                receptor.recibirMonedas(emisor.eliminarMonedas());
                monedasMovidas++;
            }
        }

        //Registrar en el receptor las monedas que recibe
        receptor.addMoverHistorial(monedasMovidas);

        //Si es el último eslabón (i=8), las monedas salen del sistema
        if (i == jugadores.size() - 2) {
            procesados += monedasMovidas;
            enSistema -= monedasMovidas;
            troughput.add(procesados);
        }
    }


    public boolean JuegoTerminado() {
        return turnos == 20;
    }

    //GETTERS
    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }

    public ArrayList<Integer> getTroughput() {
        return troughput;
    }

    public ArrayList<Integer> getNumeroSistema() {
        return NumeroSistema;
    }

    public int getTurnos() {
        return turnos;
    }

}