package org.example.pracitca3_algoritmos;

import java.util.ArrayList;

public class Jugador {
    private Dado dado;
    private int personasQuePuedeProcesar;
    private ColaCircular<Moneda> colaProcesamiento;
    private ArrayList<Integer> tirarHistorial;
    private ArrayList<Integer> moverHistorial;

    //Constructor
    public Jugador(){
        this.dado=new Dado();
        personasQuePuedeProcesar=0;
        colaProcesamiento=new ColaCircular<>(100);
        tirarHistorial=new ArrayList<>();
        moverHistorial=new ArrayList<>();
    }

    public void addTirarHistorial(int n){
        tirarHistorial.add(n);
    }

    public void addMoverHistorial(int n){
        moverHistorial.add(n);
    }

    public void tirarDado(){
        dado.tirar();
        setPersonasQuePuedeProcesar(dado.getValor());
    }

    public void ingresarMonedas(int recibidos, boolean nuevas){
        for(int i=0; i<recibidos; i++){
            Moneda p = new Moneda(nuevas);
            colaProcesamiento.insertarCircular(p);
        }
    }

    public void recibirMonedas(Moneda p){
        colaProcesamiento.insertarCircular(p);
    }

    public Moneda eliminarMonedas(){
        return colaProcesamiento.eliminarCircular();
    }


    //SETTERS Y GETTERS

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

    public ArrayList<Integer> getTirarHistorial(){
        return tirarHistorial;
    }

    public ArrayList<Integer> getMoverHistorial(){
        return moverHistorial;
    }


    public String toString(){
        return "Jugador "+colaProcesamiento.toString()+dado;
    }
}