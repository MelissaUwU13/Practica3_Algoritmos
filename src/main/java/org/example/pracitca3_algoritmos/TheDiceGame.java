package org.example.pracitca3_algoritmos;

import java.util.ArrayList;

public class TheDiceGame {
    private ArrayList<Jugador> players;
    private ArrayList<Integer> troughput;
    private ArrayList<Integer> numberInSystem;
    private int turnos;
    private int procesados;
    private int enSistema;

    public TheDiceGame() {
        players = new ArrayList<>();
        turnos = 0;
        procesados = 0;
        troughput = new ArrayList<>();
        numberInSystem = new ArrayList<>();
        numberInSystem.add(36);
        enSistema = 36;
        initPlayers();   // ahora crea exactamente 10 jugadores
        initPeople();
    }

    public void initPlayers() {
        for (int i = 0; i < 10; i++) {   // 10 jugadores (índices 0..9)
            players.add(new Jugador());
        }
    }

    public void initPeople() {
        // Los primeros 9 jugadores reciben 4 personas cada uno (total 36)
        for (int i = 0; i < players.size() - 1; i++) {
            players.get(i).recievePeople(4, false);
        }
    }

    public void roll() {
        if (isGameOver()) return;
        for (Jugador p : players) {
            p.tirarDado();
            p.addRollHistory(p.getPersonasQuePuedeProcesar());
        }
    }

    public void move() {
        if (isGameOver()) return;
        // El bucle va desde el penúltimo jugador (índice 8) hasta el primero (0)
        for (int i = players.size() - 2; i >= 0; i--) {
            passDices(i);
        }
        turnos++;
        numberInSystem.add(enSistema);
    }

    public void passDices(int i) {
        Jugador emisor = players.get(i);
        Jugador receptor = players.get(i + 1);
        int capacidad = emisor.getPersonasQuePuedeProcesar();
        int movedPeople = 0;

        if (i == 0) {
            // El primer jugador recibe personas nuevas del exterior
            receptor.recievePeople(capacidad, true);
            movedPeople = capacidad;
            enSistema += capacidad;
        } else {
            for (int j = 0; j < capacidad; j++) {
                if (!emisor.getColaProcesamiento().colaVacia()) {
                    receptor.recieve(emisor.remove());
                    movedPeople++;
                }
            }
        }

        if (i == players.size() - 2) {   // último eslabón (i=8 cuando hay 10 jugadores)
            procesados += movedPeople;
            enSistema -= movedPeople;
            troughput.add(procesados);
        }
        emisor.addMoveHistory(movedPeople);
    }

    public boolean isGameOver() {
        return turnos == 20;
    }

    // Getters
    public ArrayList<Jugador> getPlayers() { return players; }
    public ArrayList<Integer> getTroughput() { return troughput; }
    public ArrayList<Integer> getNumberInSystem() { return numberInSystem; }
    public int getTurnos() { return turnos; }
}