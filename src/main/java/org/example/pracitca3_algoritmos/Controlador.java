package org.example.pracitca3_algoritmos;

import javafx.stage.Stage;

public class Controlador {
    private Stage stage;
    private JuegoGUI vista;
    private TheDiceGame juego;
    private boolean turnoRoll = true;

    public Controlador(Stage stage) {
        this.stage = stage;
        this.juego = new TheDiceGame();
        this.vista = new JuegoGUI(stage);
    }

    public void iniciar() {
        vista.start();

        vista.getMoverButton().setText("TIRAR DADOS");

        vista.getMoverButton().setOnAction(e -> {
            //si se termina el juego, se reinicia el juego
            if (juego.JuegoTerminado()) {
                juego.reiniciar();
                turnoRoll = true;
                vista.getMoverButton().setText("TIRAR DADOS");
                vista.actualizar(juego);
                return;
            }

            if (turnoRoll) {
                juego.tirar();
                vista.getMoverButton().setText("MOVER");
            }

            else {
                juego.mover();
                vista.getMoverButton().setText("TIRAR DADOS");
            }

            turnoRoll = !turnoRoll;
            vista.actualizar(juego);
        });


        vista.getBtnGrafica1().setOnAction(e -> {
            vista.mostrarGrafica1(juego);
        });

        vista.getBtnGrafica2().setOnAction(e -> {
            vista.mostrarGrafica2(juego);
        });

        vista.getBtnGrafica3().setOnAction(e -> {
            vista.mostrarGrafica3(juego);
        });


        vista.actualizar(juego);
    }
}