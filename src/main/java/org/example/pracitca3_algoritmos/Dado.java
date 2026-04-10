package org.example.pracitca3_algoritmos;

import java.util.Random;

public class Dado {
    private int valor;
    private int numeroCaras;

    //constructores

    public Dado(){
        this.numeroCaras=6;
        this.valor=1;
    }

    public Dado(int caras){
        this.numeroCaras=caras;
        this.valor=1;
    }

    //Devuelve un valor del 1 al 6
    public int tirar(){
        Random rnd = new Random();
        valor=rnd.nextInt(numeroCaras)+1;
        return valor;
    }

    //Devuelve el valor actual del dado
    public int getValor(){
        return valor;
    }

    public String toString(){
        return "|"+valor+"|";
    }
}