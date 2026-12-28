package es.datawizzards.investia.escritorio;

import java.io.IOException;

import atlantafx.base.theme.PrimerDark;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class InvestiaApp extends Application {


    @Override
    public void start(Stage stage) {
        Application.setUserAgentStylesheet(new PrimerDark().getUserAgentStylesheet());

        FXMLLoader loader = new FXMLLoader(getClass().getResource("fxml/InvestiaApp.fxml"));
        javafx.geometry.Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        stage.setResizable(true);
        stage.setTitle("InvestIA - Seguimiento Financiero");
        stage.setMaximized(true);
        try {
            stage.setScene(new Scene(loader.load(), screenBounds.getWidth(), screenBounds.getHeight()));
        } catch (IOException e) {
            e.printStackTrace();
        }
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}