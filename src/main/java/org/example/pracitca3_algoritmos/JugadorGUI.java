package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class JugadorGUI extends VBox {

    private Jugador jugador;

    public JugadorGUI(Jugador jugador, int index) {
        this.jugador = jugador;

        setAlignment(Pos.CENTER);
        setSpacing(3);

        // Imagen del jugador
        int numeroImagen = (index % 10) + 1;
        String ruta = "/img/jugador_" + numeroImagen + ".png";

        try {
            Image img = new Image(getClass().getResource(ruta).toExternalForm());
            ImageView iv = new ImageView(img);
            iv.setFitWidth(35);
            iv.setFitHeight(35);
            iv.setPreserveRatio(true);

            getChildren().add(iv);
        } catch (Exception e) {
            Text fallback = new Text("Jugador" + index+1);
            getChildren().add(fallback);
        }
    }
}