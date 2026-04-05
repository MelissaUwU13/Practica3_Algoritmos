package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import java.util.ArrayList;

public class JuegoGUI {
    private Stage stage;
    private Controlador juego;
    private Label[] labels;

    public JuegoGUI(Stage stage) {
        this.stage = stage;
    }

    public void start(Stage stage) {
        juego = new Controlador(10,100);

        //creamos la imagen de fondo
        Image fondoImg = new Image(getClass().getResource("/img/fondoJuego.png").toExternalForm());
        ImageView fondo = new ImageView(fondoImg);
        fondo.setFitWidth(1262);
        fondo.setFitHeight(799);

        HBox estacionesUI = new HBox(10);
        labels = new Label[5];

        for (int i = 0; i < 5; i++) {
            labels[i] = new Label("E" + i + ": 0");
            estacionesUI.getChildren().add(labels[i]);
        }

        Button turnoBtn = new Button("Avanzar turno");

        turnoBtn.setOnAction(e -> {
            juego.jugarTurno();
            actualizarUI();
        });

        VBox menu = new VBox(20, estacionesUI, turnoBtn);
        menu.setAlignment(Pos.BOTTOM_CENTER);

        StackPane root = new StackPane(fondo,menu);

        Scene scene = new Scene(root, 1024, 500);
        scene.getStylesheets().add("/estilo.css");
        stage.setScene(scene);
        stage.setTitle("Dice Game");
        stage.show();

        actualizarUI();
    }

    private void actualizarUI() {
        for (int i = 0; i < labels.length; i++) {
            int size = tamañoCola(juego.getEstaciones().get(i).getColaEntrada());
            labels[i].setText("E" + i + ": " + size);
        }
    }

    private int tamañoCola(ColaSimple<Jugador> cola) {
        if (cola.getInicio() == -1) return 0;
        return cola.getFin() - cola.getInicio() + 1;
    }

}
