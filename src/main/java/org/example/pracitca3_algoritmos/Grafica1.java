package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Grafica1 extends VBox {

    private GraficaBase graficaTirar;
    private GraficaBase graficaMover;
    private ComboBox<String> selectorJugador;
    private TheDiceGame juego; //referencia al juego

    //GRAFICA DE LO QUE LE SALIO EN EL DADO Y LO QUE RECIBIO

    public Grafica1(TheDiceGame juego) {
        this.juego = juego;

        //Crear las dos gráficas
        graficaTirar = new GraficaBase("Tiradas de dados (Roll)", "Valor del dado");
        graficaMover = new GraficaBase("Monedas movidas (Move)", "Cantidad");

        //Selector de jugador (1 a 10)
        selectorJugador = new ComboBox<>();
        for (int i = 1; i <= 10; i++) {
            selectorJugador.getItems().add("Jugador " + i);
        }
        selectorJugador.setValue("Jugador 1");
        selectorJugador.setOnAction(e -> actualizarGraficas());

        HBox contenedorGraficas = new HBox(20, graficaTirar, graficaMover);
        contenedorGraficas.setAlignment(Pos.CENTER);

        this.getChildren().addAll(selectorJugador,contenedorGraficas);
        this.setSpacing(15);
        this.setAlignment(Pos.CENTER);
        this.setStyle("-fx-padding: 20; -fx-background-color: white;");

        actualizarGraficas();
    }

    private void actualizarGraficas() {
        if (juego == null) return;

        String seleccion = selectorJugador.getValue();
        int idx = Integer.parseInt(seleccion.split(" ")[1]) - 1; // 0-based

        Jugador jugador = juego.getJugadores().get(idx);

        //Obtener historiales
        var tirarHistorial = jugador.getTirarHistorial();
        var moverHistorial = jugador.getMoverHistorial();

        //Actualizar gráficas
        graficaTirar.actualizarGrafica(tirarHistorial, "Tiradas - " + seleccion);
        graficaMover.actualizarGrafica(moverHistorial, "Movimientos - " + seleccion);
    }

    public Button btnVolver() {
        Button back = new Button("<< Volver");
        back.setStyle("-fx-background-color: #4c64e4; -fx-text-fill: white;");
        return back;
    }
}