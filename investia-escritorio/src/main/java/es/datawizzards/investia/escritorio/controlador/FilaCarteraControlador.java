package es.datawizzards.investia.escritorio.controlador;

import java.util.Locale;

import es.datawizzards.investia.comun.dto.RespuestaCartera;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FilaCarteraControlador {
    @FXML 
    private Label ticker;
    @FXML 
    private Label precio;
    @FXML
    private Label nombre;
    @FXML
    private Label cambio;

    public void rellenarFila(RespuestaCartera respuestaCartera) {
        ticker.setText(respuestaCartera.ticker());
         precio.setText(String.format(Locale.US,"%.2f", respuestaCartera.precioActual()));
        nombre.setText(respuestaCartera.nombre());
        if(respuestaCartera.cambioPorcentual() < 0) {
            cambio.getStyleClass().add("cambio-negativo");
        }else {
            cambio.getStyleClass().add("cambio-positivo");
        }
        cambio.setText(String.format(Locale.US,"(%.2f%%)", respuestaCartera.cambioPorcentual()));
        
    }

    public Label getTicker() {
        return ticker;
    }
    public void setTicker(Label ticker) {
        this.ticker = ticker;
    }
    public Label getPrecio() {
        return precio;
    }
    public void setPrecio(Label precio) {
        this.precio = precio;
    }
    public Label getNombre() {
        return nombre;
    }
    public void setNombre(Label nombre) {
        this.nombre = nombre;
    }
    public Label getCambio() {
        return cambio;
    }
    public void setCambio(Label cambio) {
        this.cambio = cambio;
    } 

    
}
