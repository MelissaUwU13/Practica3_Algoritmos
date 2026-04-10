package org.example.pracitca3_algoritmos;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class GraficaBase extends VBox {

    private BarChart <String, Number> barGraph;
    private XYChart.Series<String, Number> series;

    public GraficaBase (String title, String yAxisLabel){
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Turnos");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel(yAxisLabel);

        barGraph = new BarChart<>(xAxis, yAxis);
        barGraph.setTitle(title);

        barGraph.setLegendVisible(false);

        series = new XYChart.Series<>();
        barGraph.getData().add(series);

        this.getChildren().add(barGraph);
        this.setStyle("-fx-background-color: white; -fx-padding: 10;");
        this.getStylesheets().add(getClass().getResource("/CSS/Styles.css").toExternalForm());
    }

    public void updateChart(ArrayList<Integer> historyData) {
        series.getData().clear();

        for (int i = 0; i < historyData.size(); i++) {
            String turnoStr = String.valueOf(i + 1);

            series.getData().add(new XYChart.Data<>(turnoStr, historyData.get(i)));
        }

    }
}