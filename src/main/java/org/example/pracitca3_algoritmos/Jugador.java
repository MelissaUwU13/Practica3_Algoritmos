package org.example.pracitca3_algoritmos;

import java.util.ArrayList;

public class Jugador {
    private Dado dado;
    private int personasQuePuedeProcesar;
    private ColaCircular<Jugadores> colaProcesamiento;
    private ArrayList<Integer> rollHistory;
    private ArrayList<Integer> moveHistory;

    public Jugador(){
        this.dado=new Dado();
        personasQuePuedeProcesar=0;
        colaProcesamiento=new ColaCircular<>(100);
        rollHistory=new ArrayList<>();
        moveHistory=new ArrayList<>();
    }

    public ArrayList<Integer> getRollHistory(){
        return rollHistory;
    }

    public ArrayList<Integer> getMoveHistory(){
        return moveHistory;
    }

    public void addRollHistory(int n){rollHistory.add(n);}
    public void addMoveHistory(int n){moveHistory.add(n);}

    public void tirarDado(){
        dado.tirar();
        setPersonasQuePuedeProcesar(dado.getValor());
    }
    public void recievePeople(int recibidos, boolean nuevas){
        for(int i=0; i< recibidos; i++){
            Jugadores p = new Jugadores(nuevas);
            colaProcesamiento.insertar(p);

        }
    }

    public void recieve(Jugadores p){
        colaProcesamiento.insertar(p);
    }

    public Jugadores remove(){
        return colaProcesamiento.eliminar();
    }

    public void recievePeople(int recibidos){
        for(int i=0; i< recibidos; i++){
            Jugadores p = new Jugadores();
            colaProcesamiento.insertar(p);
        }
    }

    public void removePeople(int atendidos){
        for(int i=0; i<atendidos; i++){
            if(!colaProcesamiento.colaVacia()){
                colaProcesamiento.eliminar();
            }
        }
    }

    //SETTERS
    public void setColaProcesamiento(ColaCircular<Jugadores> colaProcesamiento) {
        this.colaProcesamiento = colaProcesamiento;
    }

    public void setDado(Dado dado) {
        this.dado = dado;
    }

    public void setPersonasQuePuedeProcesar(int personasQuePuedeProcesar) {
        this.personasQuePuedeProcesar = personasQuePuedeProcesar;
    }
    //GETTERS

    public int getPersonasQuePuedeProcesar() {
        return personasQuePuedeProcesar;
    }

    public ColaCircular<Jugadores> getColaProcesamiento() {
        return colaProcesamiento;
    }

    public Dado getDado() {
        return dado;
    }

    public String toString(){
        return "🤖"+colaProcesamiento.toString()+dado;
    }
}