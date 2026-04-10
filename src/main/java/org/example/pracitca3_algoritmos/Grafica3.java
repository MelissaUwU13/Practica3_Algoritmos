package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class Grafica3 extends VBox {
    private Button back;
    private GraficaBase graph;


    public Grafica3(){
        back=new Button("<<");
        back.setStyle("-fx-border-radius: 10;" +
                "-fx-border-color: rgb(76,100,228);" +
                "-fx-background-radius: 10;" +
                "-fx-background-color: rgb(114,164,239);" +
                "-fx-font-size: 15;" +
                "-fx-font-family: 'Book Antiqua';" +
                "-fx-text-fill: #000000;" +
                "-fx-font-weight: bold;" );

        graph=new GraficaBase("IN SYSTEM", "IN SYSTEM");
        this.setAlignment(Pos.CENTER);

        this.getChildren().addAll( graph, back);
    }


    public Button getBack() {
        return back;
    }

    public GraficaBase getGraph() {
        return graph;
    }
}