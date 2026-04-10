package org.example.pracitca3_algoritmos;

public class Jugadores {
    public boolean nuevo;

    public Jugadores(){
        this.nuevo=true;
    }

    public Jugadores(boolean nueva){
        this.nuevo= nueva;
    }

    public boolean isNuevo() {
        return nuevo;
    }

    public void setNuevo(boolean nuevo) {
        this.nuevo = nuevo;
    }

    public String toString(){
        return (nuevo)?"@":"0";
    }
}