package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;

public class MonedaGUI extends StackPane {
    public MonedaGUI(boolean nueva) {
        setPrefSize(25, 25);
        setAlignment(Pos.CENTER);

        try {
            String ruta = nueva ? "/img/moneda1.png" : "/img/moneda2.png";
            Image img = new Image(getClass().getResource(ruta).toExternalForm());
            ImageView iv = new ImageView(img);
            iv.setFitWidth(20);
            iv.setFitHeight(20);
            iv.setPreserveRatio(true);
            getChildren().add(iv);
        } catch (Exception e) {
            Text texto = new Text(nueva ? "🆕" : "💰");
            texto.setStyle("-fx-font-size: 14px;");
            getChildren().add(texto);
        }

        setOnMouseEntered(e -> { setScaleX(1.2); setScaleY(1.2); });
        setOnMouseExited(e -> { setScaleX(1.0); setScaleY(1.0); });
    }
}