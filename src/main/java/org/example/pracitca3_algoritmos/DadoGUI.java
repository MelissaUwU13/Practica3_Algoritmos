package org.example.pracitca3_algoritmos;

import javafx.animation.RotateTransition;
import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class DadoGUI extends StackPane {

    private Dado dado;
    private ImageView imagenDado;
    private int ultimoValor;

    public DadoGUI() {
        this.dado = new Dado();

        imagenDado = new ImageView();
        imagenDado.setFitWidth(60);
        imagenDado.setFitHeight(60);
        imagenDado.setPreserveRatio(true);

        // Mostrar cara inicial
        cargarImagenDado(1);

        getChildren().add(imagenDado);

        setStyle("-fx-cursor: hand;");
    }

    private void cargarImagenDado(int valor) {
        try {
            // 🎲 IMPORTANTE: nombres exactos de tus imágenes
            String ruta = "/img/dado" + valor + ".png";

            Image img = new Image(getClass().getResource(ruta).toExternalForm());
            imagenDado.setImage(img);

        } catch (Exception e) {
            // 🟡 fallback si falla la imagen
            getChildren().clear();

            javafx.scene.shape.Rectangle rect = new javafx.scene.shape.Rectangle(60, 60);
            rect.setFill(javafx.scene.paint.Color.WHITE);
            rect.setStroke(javafx.scene.paint.Color.BLACK);

            Text texto = new Text(String.valueOf(valor));
            texto.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

            getChildren().addAll(rect, texto);
        }
    }

    public int getUltimoValor() {
        return ultimoValor;
    }
}