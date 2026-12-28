package es.datawizzards.investia.api.controlador;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import es.datawizzards.investia.api.mercado.ScriptService;
import es.datawizzards.investia.api.mercado.YahooFinanceService;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.ObjectNode;

@RestController
@RequestMapping("/datosMercado")
public class ScriptController {
    private final ScriptService scriptService;
    private final Map<String, String> intervaloPorPeriodo;
    private final YahooFinanceService yahooFinanceService;

    private final ArrayList<String> tiposDeActivosPermitidos;

    public ScriptController(ScriptService scriptService, YahooFinanceService yahooFinanceService) {
        this.scriptService = scriptService;
        this.intervaloPorPeriodo = Map.of(
        "1d", "5m",
        "5d", "30m",
        "1mo", "1d",
        "1y", "1d",
        "max", "1mo");

        this.tiposDeActivosPermitidos = new ArrayList<String>(List.of("EQUITY", "ETF"));
        
        this.yahooFinanceService = yahooFinanceService;

        }
        

    @GetMapping("/superior")
    public JsonNode ejecutarSuperior (@RequestParam(required = true) String ticker) {
        if (ticker.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El ticker no puede estar vacio");
        }
        JsonNode json = yahooFinanceService.obtenerPrecioIntradia(ticker);

        
        return json;
        
    }

    @GetMapping("/panel")
    public JsonNode ejecutarPanel (@RequestParam(required = true) String ticker) {
        if (ticker.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El ticker no puede estar vacio");
        }
        ArrayList<String> argumentos = new ArrayList<String>(List.of(
             "panel",
            ticker
        ));
        JsonNode json= scriptService.ejecutar(argumentos);
        return json;
        
    }

    @GetMapping("/cartera")
    public JsonNode ejecutarCartera (@RequestParam(required = true) String ticker) {
        if (ticker.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El ticker no puede estar vacio");
        }
       JsonNode json = yahooFinanceService.obtenerDatosCartera(ticker);
        return json;
        
    }

    @GetMapping("/historico")
    public JsonNode ejecutarHistorico (@RequestParam(required = true) String ticker,
    @RequestParam(required = true) String periodo) {
        if (ticker.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El ticker no puede estar vacio");
        }
        if (!intervaloPorPeriodo.containsKey(periodo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El periodo no es válido");
        }

        ArrayList<String> argumentos = new ArrayList<String>(List.of(
             "historico",
            ticker,
            periodo,
            intervaloPorPeriodo.get(periodo)
        ));
        JsonNode json= scriptService.ejecutar(argumentos);
        return json;
        
    }

    @GetMapping("busqueda")
    public JsonNode hacerBusqueda(@RequestParam String nombre) {
        if(nombre.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"El nombre no puede estar vacío");
        }
        JsonNode json = yahooFinanceService.obtenerBusqueda(nombre);
        Iterator<JsonNode> iteratorQuotes = json.iterator();
        while (iteratorQuotes.hasNext()) {
            JsonNode quote = iteratorQuotes.next();
            if (!tiposDeActivosPermitidos.contains(quote.path("quoteType").asString())) {
                iteratorQuotes.remove();
            }
            else {
                ObjectNode quoteObjectNode= (ObjectNode)quote;
                quoteObjectNode.remove(List.of("exchange", "shortname", "quoteType", 
                "index", "score", "typeDisp", "sectorDisp", "industry", "industryDisp", "dispSecIndFlag", "isYahooFinance"));
            }
                
        }
        return json;
    }
    
    
}
