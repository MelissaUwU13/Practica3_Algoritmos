package org.example.pracitca3_algoritmos;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class DadoGUI extends StackPane {

    private ImageView imagenDado;

    public DadoGUI() {
        imagenDado = new ImageView();
        imagenDado.setFitWidth(40);
        imagenDado.setFitHeight(40);
        imagenDado.setPreserveRatio(true);

        getChildren().add(imagenDado);

        //valor inicial
        setValor(1);
    }

    public void setValor(int valor) {

        //crea la ruta de la imagen del dado
        String ruta = "/img/dado" + valor + ".png";

        //creamos la imagen
        Image img = new Image(
                getClass().getResource(ruta).toExternalForm()
        );

        imagenDado.setImage(img);
    }
}