package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

//MODIFICAAAR - AGREGAR MAS FALTA PA QUE SE GRAFIQUEN EN UNA SOLA??
public class Grafica1 extends VBox {
    private GraficaBase rollGraph;
    private GraficaBase moveGraph;

    public Grafica1(){
        rollGraph=new GraficaBase("TIRADAS", "VALOR");
        moveGraph=new GraficaBase("MOVIMIENTOS", "VALOR");
        this.getChildren().addAll(rollGraph, moveGraph);
        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);
    }

    public GraficaBase getRollGraph(){
        return rollGraph;
    }

    public GraficaBase getMoveGraph() {
        return moveGraph;
    }
}