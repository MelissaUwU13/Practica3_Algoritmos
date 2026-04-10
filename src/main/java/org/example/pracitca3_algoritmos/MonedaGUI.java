package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class MonedaGUI extends StackPane {

    public MonedaGUI(boolean nueva) {
        setPrefSize(17, 17);
        setAlignment(Pos.CENTER);

        //dependiendo de como se ingreso la moneda, sera la imagen que representara
        String ruta = nueva ? "/img/moneda1.png" : "/img/moneda2.png";

        //creamos la imagen
        ImageView iv = new ImageView(
                new Image(getClass().getResource(ruta).toExternalForm())
        );

        iv.setFitWidth(15);
        iv.setFitHeight(15);
        iv.setPreserveRatio(true);

        getChildren().add(iv);
    }
}