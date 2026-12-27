package es.datawizzards.investia.escritorio;

import atlantafx.base.theme.PrimerLight;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class InvestiaApp extends Application {

    private int pulsaciones = 0;

    @Override
    public void start(Stage stage) {
        Application.setUserAgentStylesheet(new PrimerLight().getUserAgentStylesheet());

        Label versiones = new Label("Java " + System.getProperty("java.version")
                + " - JavaFX " + System.getProperty("javafx.version"));
        Label contador = new Label("Pulsaciones: 0");

        Button boton = new Button("Pulsar");
        boton.setOnAction(evento -> {
            pulsaciones++;
            contador.setText("Pulsaciones: " + pulsaciones);
        });

        VBox raiz = new VBox(12, versiones, contador, boton);
        raiz.setAlignment(Pos.CENTER);
        raiz.setPadding(new Insets(24));

        stage.setTitle("Hola JavaFX");
        stage.setScene(new Scene(raiz, 400, 220));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}