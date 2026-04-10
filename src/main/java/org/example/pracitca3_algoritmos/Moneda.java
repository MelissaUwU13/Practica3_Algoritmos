package org.example.pracitca3_algoritmos;

public class Moneda {
    public boolean nuevo;

    public Moneda(){
        this.nuevo=true;
    }

    public Moneda(boolean nueva){
        this.nuevo= nueva;
    }

    public boolean isNuevo() {
        return nuevo;
    }


    //lo uso??
    public void setNuevo(boolean nuevo) {
        this.nuevo = nuevo;
    }

    public String toString(){
        return (nuevo)?"@":"0";
    }
}