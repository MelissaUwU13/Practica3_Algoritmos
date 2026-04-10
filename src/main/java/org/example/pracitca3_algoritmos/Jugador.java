package org.example.pracitca3_algoritmos;

import java.util.ArrayList;

public class Jugador {
    private Dado dado;
    private int personasQuePuedeProcesar;
    private ColaCircular<Moneda> colaProcesamiento;

    //modificar names
    private ArrayList<Integer> rollHistory;
    private ArrayList<Integer> moveHistory;

    public Jugador(){
        this.dado=new Dado();
        personasQuePuedeProcesar=0;
        colaProcesamiento=new ColaCircular<>(100);
        rollHistory=new ArrayList<>();
        moveHistory=new ArrayList<>();
    }



    //modificar names

    public void addRollHistory(int n){
        rollHistory.add(n);
    }

    public void addMoveHistory(int n){
        moveHistory.add(n);
    }



    public void tirarDado(){
        dado.tirar();
        setPersonasQuePuedeProcesar(dado.getValor());
    }

    public void ingresarMonedas(int recibidos, boolean nuevas){
        for(int i=0; i<recibidos; i++){
            Moneda p = new Moneda(nuevas);
            colaProcesamiento.insertar(p);
        }
    }

    public void recibirMonedas(Moneda p){
        colaProcesamiento.insertar(p);
    }

    public Moneda eliminarMonedas(){
        return colaProcesamiento.eliminar();
    }






    //REVISAR QUE HACE ESTO??

    public void recievePeople(int recibidos){
        for(int i=0; i< recibidos; i++){
            Moneda p = new Moneda();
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






    //SETTERS Y GETTERS

    public void setColaProcesamiento(ColaCircular<Moneda> colaProcesamiento) {
        this.colaProcesamiento = colaProcesamiento;
    }

    public void setDado(Dado dado) {
        this.dado = dado;
    }

    public void setPersonasQuePuedeProcesar(int personasQuePuedeProcesar) {
        this.personasQuePuedeProcesar = personasQuePuedeProcesar;
    }

    public int getPersonasQuePuedeProcesar() {
        return personasQuePuedeProcesar;
    }

    public ColaCircular<Moneda> getColaProcesamiento() {
        return colaProcesamiento;
    }

    public Dado getDado() {
        return dado;
    }


    //MODIFICAR NAMES

    public ArrayList<Integer> getRollHistory(){
        return rollHistory;
    }

    public ArrayList<Integer> getMoveHistory(){
        return moveHistory;
    }


    public String toString(){
        return "Jugador "+colaProcesamiento.toString()+dado;
    }
}