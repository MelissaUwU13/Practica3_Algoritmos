package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import java.util.ArrayList;

public class Grafica3 extends VBox {
    private GraficaBase graph;
    private Button back;

    public Grafica3() {
        graph = new GraficaBase("Número en sistema", "Personas");
        back = new Button("<< Volver");
        back.setStyle("-fx-border-radius: 10;" +
                "-fx-border-color: rgb(76,100,228);" +
                "-fx-background-radius: 10;" +
                "-fx-background-color: rgb(114,164,239);" +
                "-fx-font-size: 15;" +
                "-fx-font-family: 'Book Antiqua';" +
                "-fx-text-fill: #ffffff;" +
                "-fx-font-weight: bold;" );
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(graph, back);
    }

    public void update(TheDiceGame juego) {
        ArrayList<Integer> numberInSystem = juego.getNumeroSistema();
        graph.actualizarGrafica(numberInSystem, "Personas en el sistema (WIP)");
    }

    public Button getBack() { return back; }
}