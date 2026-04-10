package org.example.pracitca3_algoritmos;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;

public class JuegoGUI {
    private Stage stage;
    private VBox[] estacionesVBox;
    private Label[] dadosLabels;      // para mostrar el valor del dado de cada jugador
    private Button btnMover, btnGrafica1, btnGrafica2, btnGrafica3;
    private Label labelTurnos;

    public JuegoGUI(Stage stage) {
        this.stage = stage;
    }

    public void start() {
        Image fondoImg = new Image(getClass().getResource("/img/fondoJuego.png").toExternalForm());
        ImageView fondo = new ImageView(fondoImg);
        fondo.setFitWidth(1024);
        fondo.setFitHeight(500);

        labelTurnos = new Label("Turno: 0");
        labelTurnos.setStyle("-fx-text-fill: #000000; -fx-font-size: 18px; -fx-font-weight: bold;");

        HBox estacionesPanel = new HBox(10);
        estacionesPanel.setAlignment(Pos.CENTER_LEFT);
        estacionesPanel.setPadding(new Insets(10));

        estacionesVBox = new VBox[10];
        dadosLabels = new Label[10];

        for (int i = 0; i < 10; i++) {
            VBox estacion = new VBox(5);
            estacion.setAlignment(Pos.TOP_CENTER);
            estacion.setStyle("-fx-background-color: rgba(65,85,188,0.5); -fx-padding: 10;");
            estacion.setPrefWidth(90);

            Label titulo = new Label("Jugador " + (i + 1));
            titulo.setStyle("-fx-text-fill: white;");

            // Contenedor del jugador (imagen + capacidad)
            VBox jugadorBox = new VBox();
            jugadorBox.setAlignment(Pos.CENTER);

            // Contenedor de monedas (personas en cola)
            FlowPane monedasPane = new FlowPane(5, 5);
            monedasPane.setPrefWrapLength(80);

            // Label para mostrar el dado del jugador
            Label dadoLabel = new Label("🎲 ?");
            dadoLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");

            estacion.getChildren().addAll(titulo, jugadorBox, monedasPane, dadoLabel);
            estacionesPanel.getChildren().add(estacion);

            estacionesVBox[i] = estacion;
            dadosLabels[i] = dadoLabel;
        }

        ScrollPane scrollEstaciones = new ScrollPane(estacionesPanel);
        scrollEstaciones.setFitToHeight(true);
        scrollEstaciones.setPannable(true);
        scrollEstaciones.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollEstaciones.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollEstaciones.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollEstaciones.setMaxHeight(650);

        btnMover = new Button("TIRAR DADOS");
        btnMover.getStyleClass().add("boton-mover");

        btnGrafica1 = new Button("Grafica 1");
        btnGrafica1.getStyleClass().add("boton-grafica");

        btnGrafica2 = new Button("Grafica 2");
        btnGrafica2.getStyleClass().add("boton-grafica");

        btnGrafica3 = new Button("Grafica 3");
        btnGrafica3.getStyleClass().add("boton-grafica");

        HBox menu = new HBox(20, btnMover, btnGrafica1,btnGrafica2,btnGrafica3);
        menu.setAlignment(Pos.CENTER);

        VBox layout = new VBox(20, labelTurnos, scrollEstaciones, menu);
        layout.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(fondo, layout);
        Scene scene = new Scene(root, 1024, 500);
        scene.getStylesheets().add("/estilo.css");

        stage.setScene(scene);
        stage.setTitle("The Dice Game");
        stage.show();
    }

    public Button getMoverButton() {
        return btnMover;
    }

    public void actualizar(TheDiceGame juego) {
        labelTurnos.setText("Turno: " + juego.getTurnos());

        for (int i = 0; i < juego.getPlayers().size(); i++) {
            VBox estacionBox = estacionesVBox[i];
            Jugador jugador = juego.getPlayers().get(i);

            // Actualizar el dado del jugador
            int valorDado = jugador.getDado().getValor();
            dadosLabels[i].setText("🎲 " + valorDado);

            // Actualizar la imagen del jugador y su capacidad
            VBox jugadorBox = (VBox) estacionBox.getChildren().get(1);
            jugadorBox.getChildren().clear();
            jugadorBox.getChildren().add(new JugadorGUI(jugador, i));

            // Actualizar las monedas (personas en cola)
            FlowPane monedasPane = (FlowPane) estacionBox.getChildren().get(2);
            monedasPane.getChildren().clear();
            Object[] personas = jugador.getColaProcesamiento().toArray();
            for (Object obj : personas) {
                Jugadores persona = (Jugadores) obj;   // ← convertir a Jugadores
                monedasPane.getChildren().add(new MonedaGUI(persona.isNuevo())); // ← pasar si es nueva
            }
        }
    }

    public void mostrarFin(int turnos) {
        javafx.scene.control.Alert alert =
                new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        alert.setTitle("Juego terminado");
        alert.setContentText("Se completaron los 20 turnos");
        alert.showAndWait();
    }
}