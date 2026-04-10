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
    private DadoGUI[] dadosGUI;
    private Button btnMover, btnGrafica1, btnGrafica2, btnGrafica3;
    private Label labelTurnos;

    public JuegoGUI(Stage stage) {
        this.stage = stage;
    }

    public void start() {
        Image fondoImg = new Image(getClass().getResource("/img/fondoJuego.png").toExternalForm());
        ImageView fondo = new ImageView(fondoImg);
        fondo.setFitWidth(2000);
        fondo.setFitHeight(900);

        labelTurnos = new Label("Turno: 0");
        labelTurnos.setStyle("-fx-text-fill: #000000; -fx-font-size: 18px; -fx-font-weight: bold;");

        HBox estacionesPanel = new HBox(10);
        estacionesPanel.setAlignment(Pos.CENTER_LEFT);
        estacionesPanel.setPadding(new Insets(10));

        estacionesVBox = new VBox[10];
        dadosGUI = new DadoGUI[10];

        for (int i = 0; i < 10; i++) {
            VBox estacion = new VBox(5);
            estacion.setAlignment(Pos.TOP_CENTER);
            estacion.setStyle("-fx-background-color: rgba(65,85,188,0.5); -fx-padding: 10;");
            estacion.setPrefWidth(115);

            Label titulo = new Label("Jugador " + (i + 1));
            titulo.setStyle("-fx-text-fill: white;");

            // Contenedor del jugador (imagen + capacidad)
            VBox jugadorBox = new VBox();
            jugadorBox.setAlignment(Pos.CENTER);

            // Contenedor de monedas (personas en cola)
            FlowPane monedasPane = new FlowPane(5, 5);
            monedasPane.setPrefWrapLength(100);

            DadoGUI dadoGUI = new DadoGUI();

            estacion.getChildren().addAll(titulo, jugadorBox,monedasPane, dadoGUI);
            estacionesPanel.getChildren().add(estacion);

            estacionesVBox[i] = estacion;
            dadosGUI[i] = dadoGUI;
        }

        ScrollPane scrollEstaciones = new ScrollPane(estacionesPanel);
        scrollEstaciones.setFitToHeight(true);
        scrollEstaciones.setPannable(true);
        scrollEstaciones.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollEstaciones.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollEstaciones.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollEstaciones.setMaxHeight(530);

        btnMover = new Button("TIRAR DADOS");
        btnMover.getStyleClass().add("boton-mover");

        btnGrafica1 = new Button("GRAFICA 1");
        btnGrafica1.getStyleClass().add("boton-grafica");

        btnGrafica2 = new Button("GRAFICA 2");
        btnGrafica2.getStyleClass().add("boton-grafica");

        btnGrafica3 = new Button("GRAFICA 3");
        btnGrafica3.getStyleClass().add("boton-grafica");

        HBox menu = new HBox(20, btnMover, btnGrafica1,btnGrafica2,btnGrafica3);
        menu.setAlignment(Pos.CENTER);

        VBox layout = new VBox(20, labelTurnos, scrollEstaciones, menu);
        layout.setAlignment(Pos.TOP_CENTER);

        StackPane root = new StackPane(fondo, layout);
        Scene scene = new Scene(root, 1364, 600);
        scene.getStylesheets().add("/estilo.css");

        stage.setScene(scene);
        stage.setTitle("The Dice Game");
        stage.show();
    }


    //GETTERS
    public Button getMoverButton() {
        return btnMover;
    }

    public Button getBtnGrafica1(){
        return btnGrafica1;
    }

    public Button getBtnGrafica2(){
        return btnGrafica2;
    }

    public Button getBtnGrafica3(){
        return btnGrafica3;
    }


    public void actualizar(TheDiceGame juego) {
        labelTurnos.setText("Turno: " + juego.getTurnos());

        //actualizar todos los jugadores
        for (int i = 0; i < juego.getJugadores().size(); i++) {
            VBox estacionBox = estacionesVBox[i];
            Jugador jugador = juego.getJugadores().get(i);

            //Actualizar el dado del jugador
            int valorDado = jugador.getDado().getValor();
            dadosGUI[i].setValor(valorDado);

            //Actualizar la imagen del jugador y su capacidad
            VBox jugadorBox = (VBox) estacionBox.getChildren().get(1);
            jugadorBox.getChildren().clear();
            jugadorBox.getChildren().add(new JugadorGUI(jugador, i));


            //Actualizar las monedas
            FlowPane monedasPane = (FlowPane) estacionBox.getChildren().get(2);
            monedasPane.getChildren().clear();
            Object[] monedas = jugador.getColaProcesamiento().toArray();
            for (Object obj : monedas) {
                Moneda monedaa = (Moneda) obj;
                monedasPane.getChildren().add(new MonedaGUI(monedaa.isNuevo()));
            }
        }
    }


    public void mostrarGrafica1(TheDiceGame juego) {
        Stage stageGrafica = new Stage();
        Grafica1 grafica = new Grafica1(juego);  // pasa el juego
        Scene scene = new Scene(grafica, 900, 600);
        stageGrafica.setScene(scene);
        stageGrafica.setTitle("Gráfica de Actividad (Tirar y Mover)");
        stageGrafica.show();
        Button back = grafica.btnVolver();
        back.setOnAction(e -> stageGrafica.close());
    }

    public void mostrarGrafica2(TheDiceGame juego) {
        Stage stageGrafica = new Stage();
        Grafica2 grafica = new Grafica2();
        grafica.actualizar(juego);
        Scene scene = new Scene(grafica, 800, 600);
        stageGrafica.setScene(scene);
        stageGrafica.setTitle("Gráfica de Throughput");
        stageGrafica.show();
        grafica.volver().setOnAction(e -> stageGrafica.close());
    }

    public void mostrarGrafica3(TheDiceGame juego) {
        Stage stageGrafica = new Stage();
        Grafica3 grafica = new Grafica3();
        grafica.update(juego);
        Scene scene = new Scene(grafica, 800, 600);
        stageGrafica.setScene(scene);
        stageGrafica.setTitle("Gráfica de Número en Sistema");
        stageGrafica.show();
        grafica.getBack().setOnAction(e -> stageGrafica.close());
    }
}