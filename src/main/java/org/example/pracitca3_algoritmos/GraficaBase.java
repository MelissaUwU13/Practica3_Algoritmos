package org.example.pracitca3_algoritmos;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class GraficaBase extends VBox {

    private BarChart <String, Number> GraficaBarras;
    private XYChart.Series<String, Number> series;

    public GraficaBase (String titulo, String yAxisLabel){
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Turnos");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel(yAxisLabel);

        GraficaBarras = new BarChart<>(xAxis, yAxis);
        GraficaBarras.setTitle(titulo);

        GraficaBarras.setLegendVisible(false);
        GraficaBarras.setAnimated(false);

        series = new XYChart.Series<>();
        GraficaBarras.getData().add(series);

        this.getChildren().add(GraficaBarras);
        this.setStyle("-fx-background-color: white; -fx-padding: 10;");
        this.getStylesheets().add(getClass().getResource("/estilo.css").toExternalForm());
    }

    public void actualizarGrafica(ArrayList<Integer> data, String titulo) {
        series.getData().clear();
        for (int i = 0; i < data.size(); i++) {
            String turno = String.valueOf(i + 1);
            series.getData().add(new XYChart.Data<>(turno, data.get(i)));
        }
        GraficaBarras.setTitle(titulo);
    }
}