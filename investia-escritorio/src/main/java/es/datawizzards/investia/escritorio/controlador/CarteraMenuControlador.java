package es.datawizzards.investia.escritorio.controlador;

import java.io.IOException;
import java.util.List;

import es.datawizzards.investia.comun.dto.RespuestaCartera;
import es.datawizzards.investia.escritorio.InvestiaApp;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.VBox;

public class CarteraMenuControlador {
    @FXML
    private VBox listaCartera;

    // INICIO PRUEBA (Claude): datos inventados para ver las filas sin la API. Borrar al conectar con la API.
    @FXML
    public void initialize() {
        try {
            cargarFilas(List.of(
                new RespuestaCartera("AAPL", 344.46, -0.35, "Apple Inc."),
                new RespuestaCartera("MSFT", 480.10, 1.20, "Microsoft Corporation"),
                new RespuestaCartera("IDR.MC", 71.68, 2.15, "Indra Sistemas, S.A."),
                new RespuestaCartera("GOOG", 340.50, 1.54, "Alphabet Inc Class C"),
                new RespuestaCartera("PERP", 58.00, 0.23, "Pernod Ricard SA"),
                new RespuestaCartera("NVDA", 182.35, -2.10, "NVIDIA Corporation"),
                new RespuestaCartera("AMZN", 231.40, 0.87, "Amazon.com, Inc."),
                new RespuestaCartera("SAN.MC", 9.12, -0.64, "Banco Santander, S.A."),
                new RespuestaCartera("ITX.MC", 53.00, 1.48, "Industria de Diseño Textil, S.A."),
                new RespuestaCartera("BBVA.MC", 23.96, 0.98, "Banco Bilbao Vizcaya Argentaria, S.A."),
                new RespuestaCartera("TSLA", 455.20, -3.05, "Tesla, Inc."),
                new RespuestaCartera("META", 702.80, 0.41, "Meta Platforms, Inc."),
                new RespuestaCartera("VOO", 625.10, 0.12, "Vanguard S&P 500 ETF"),
                new RespuestaCartera("KO", 70.45, -0.22, "The Coca-Cola Company"),
                new RespuestaCartera("NFLX", 66.41, -1.24, "Netflix, Inc.")));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // FIN PRUEBA

    public void cargarFilas(List<RespuestaCartera>posiciones) throws IOException {
        for (RespuestaCartera posicion : posiciones) {
            FXMLLoader loader = new FXMLLoader(InvestiaApp.class.getResource("fxml/FilaCartera.fxml"));
            VBox fila = loader.load();
            ((FilaCarteraControlador)loader.getController()).rellenarFila(posicion);
            listaCartera.getChildren().add(fila);
        }
    }
}
