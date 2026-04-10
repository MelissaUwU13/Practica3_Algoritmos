package org.example.pracitca3_algoritmos;

import java.util.ArrayList;

public class Jugador {
    private Dado dado;
    private int MonedasAProcesar;
    private ColaCircular<Moneda> colaProcesamiento;
    private ArrayList<Integer> tirarHistorial;
    private ArrayList<Integer> moverHistorial;

    //Constructor
    public Jugador(){
        this.dado=new Dado();
        MonedasAProcesar=0;
        colaProcesamiento=new ColaCircular<>(100);
        tirarHistorial=new ArrayList<>();
        moverHistorial=new ArrayList<>();
    }

    //Metodos para agregar la informacion del jugador para la grafica 1
    public void addTirarHistorial(int n){
        tirarHistorial.add(n);
    }

    public void addMoverHistorial(int n){
        moverHistorial.add(n);
    }

    public void tirarDado(){
        dado.tirar();
        setMonedasAProcesar(dado.getValor());
    }

    //Metodos para las monedas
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

    public void setMonedasAProcesar(int MonedasAProcesar) {
        this.MonedasAProcesar = MonedasAProcesar;
    }

    public int getMonedasAProcesar() {
        return MonedasAProcesar;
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