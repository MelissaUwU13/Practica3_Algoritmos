package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import java.util.ArrayList;

public class Grafica2 extends VBox {
    private GraficaBase grafica;
    private Button regresar;

    public Grafica2() {
        grafica = new GraficaBase("Throughput", "Personas procesadas");
        regresar = new Button("<< Volver");
        regresar.setStyle("-fx-border-radius: 10;" +
                "-fx-border-color: rgb(76,100,228);" +
                "-fx-background-radius: 10;" +
                "-fx-background-color: rgb(114,164,239);" +
                "-fx-font-size: 15;" +
                "-fx-font-family: 'Book Antiqua';" +
                "-fx-text-fill: #ffffff;" +
                "-fx-font-weight: bold;" );
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(grafica, regresar);
    }

    public void actualizar(TheDiceGame juego) {
        ArrayList<Integer> throughput = juego.getTroughput();
        grafica.actualizarGrafica(throughput, "Throughput acumulado");
    }

    public Button volver() {
        return regresar;
    }
}