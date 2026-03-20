package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import java.util.ArrayList;

public class JuegoGUI {
    private Stage stage;

    public JuegoGUI(Stage stage) {
        this.stage = stage;
    }

    public void setControlador(Controlador controlador) {
   //     this.controlador = controlador;
    }

    public void mostrar() {
        //creamos la imagen de fondo
        Image fondoImg = new Image(getClass().getResource("/img/fondo.png").toExternalForm());
        ImageView fondo = new ImageView(fondoImg);
        fondo.setFitWidth(1262);
        fondo.setFitHeight(799);


        StackPane root = new StackPane();
        root.getChildren().addAll(fondo);


        Scene scene = new Scene(root, 1200, 600);
        scene.getStylesheets().add("/estilo.css");

        stage.setTitle("The Dice");
        stage.setScene(scene);
        stage.show();
    }
}
