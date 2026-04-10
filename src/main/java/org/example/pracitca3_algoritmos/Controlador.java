package org.example.pracitca3_algoritmos;

import javafx.stage.Stage;

public class Controlador {
    private Stage stage;
    private JuegoGUI vista;
    private TheDiceGame juego;

    public Controlador(Stage stage) {
        this.stage = stage;
        this.juego = new TheDiceGame();
        this.vista = new JuegoGUI(stage);
    }

    public void iniciar() {
        vista.start();

        // Acción del botón Mover
        vista.getMoverButton().setOnAction(e -> {
            if (juego.isGameOver()) {
                vista.mostrarFin(juego.getTurnos());
                return;
            }

            // 1. Tirar todos los dados
            juego.roll();

            // 2. Mover personas entre jugadores
            juego.move();

            // 3. Actualizar la interfaz
            vista.actualizar(juego);
        });

        // Estado inicial
        vista.actualizar(juego);
    }
}