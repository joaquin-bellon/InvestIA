package es.datawizzards.investia.api.mercado;

import java.math.BigDecimal;
import java.math.RoundingMode;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

@Service
public class YahooFinanceService {
    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public YahooFinanceService(RestClient.Builder builder, ObjectMapper objectMapper) {
        this.restClient = builder
                .baseUrl("https://query1.finance.yahoo.com")
                .defaultHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36")
                .defaultHeader("Accept", "application/json")
                .build();
        this.objectMapper = objectMapper;
    }

    public JsonNode obtenerPrecioIntradia(String ticker) {
        JsonNode root, meta;
        try {
            root = restClient.get()
                .uri("/v8/finance/chart/{ticker}?interval=1d&range=1d", ticker)
                .retrieve()
                .body(JsonNode.class);
        meta = root.path("chart").path("result").path(0).path("meta");
        }catch(HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No se ha encontrado el ticker: " + ticker);
        }
        
        if (meta.isMissingNode()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No se encontraron datos para el ticker: " + ticker);
        }

        double precioActual = meta.path("regularMarketPrice").asDouble();
        double cierreAnterior = meta.path("chartPreviousClose").asDouble();

        double cambioPorcentual = 0.0;
        if (cierreAnterior > 0) {
            double calculo = ((precioActual - cierreAnterior) / cierreAnterior) * 100.0;
            cambioPorcentual = BigDecimal.valueOf(calculo)
                    .setScale(2, RoundingMode.HALF_UP)
                    .doubleValue();
        }
        ObjectNode resultado = objectMapper.createObjectNode();
        resultado.put("ticker",ticker);
        resultado.put("precioActual", precioActual);
        resultado.put("cambioPorcentual", cambioPorcentual);
        return resultado;
    }

    public JsonNode obtenerDatosCartera(String ticker) {
        JsonNode root, meta,events;
        try {
            root = restClient.get()
                .uri("/v8/finance/chart/{ticker}?interval=1d&range=1y&events=div", ticker)
                .retrieve()
                .body(JsonNode.class);
        meta = root.path("chart").path("result").path(0).path("meta");
        events = root.path("chart").path("result").path(0).path("events");
        }catch(HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No se ha encontrado el ticker: " + ticker);
        }
        
        if (meta.isMissingNode()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No se encontraron datos para el ticker: " + ticker);
        }

        double precioActual = meta.path("regularMarketPrice").asDouble();

        double cambioPorcentual = BigDecimal.valueOf(meta.path("regularMarketChangePercent").asDouble())
        .setScale(2,RoundingMode.HALF_UP).doubleValue();

        double dividendos = 0;
        int cantidad = 0;
        
        JsonNode dividends = events.path("dividends");
        if (dividends.isObject()) {
            for(JsonNode div: dividends) {
                cantidad++;
                dividendos= div.path("amount").asDouble();
            }
        }
        dividendos = dividendos*cantidad;

        ObjectNode resultado = objectMapper.createObjectNode();
        resultado.put("ticker",ticker);
        resultado.put("precioActual", precioActual);
        resultado.put("cambioPorcentual", cambioPorcentual);
        resultado.put("dividend", dividendos);
        return resultado;
    }

    public JsonNode obtenerBusqueda(String nombre) {
        JsonNode root;
        
        root = restClient.get()
            .uri("/v1/finance/search?q={nombre}", nombre)
            .retrieve()
            .body(JsonNode.class);

        return (JsonNode) root.path("quotes");
    }
}
