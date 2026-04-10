package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class JugadorGUI extends VBox {

    private Jugador jugador;

    public JugadorGUI(Jugador jugador, int id) {
        this.jugador = jugador;

        setAlignment(Pos.CENTER);
        setSpacing(3);

        //Imagen del jugador
        int numeroImagen = (id % 10) + 1;
        String ruta = "/img/jugador_" + numeroImagen + ".png";

        //Creamos la imagen
        ImageView iv = new ImageView(
                new Image(getClass().getResource(ruta).toExternalForm())
        );

        iv.setFitWidth(35);
        iv.setFitHeight(35);
        iv.setPreserveRatio(true);

        getChildren().add(iv);
    }
}