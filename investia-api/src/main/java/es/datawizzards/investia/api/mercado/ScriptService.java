package es.datawizzards.investia.api.mercado;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Service
public class ScriptService {

    private final ObjectMapper mapper;
    private final String ejecutable, script;

    public ScriptService(ObjectMapper mapper,
        @Value("${investia.python.ejecutable}") String ejecutable,
        @Value("${investia.python.script}") String script) {
    this.mapper = mapper;
    this.ejecutable = ejecutable;
    this.script = script;
}

    public JsonNode ejecutar (List<String> parametros) {
        JsonNode jsonNode = null;
        ArrayList<String> argumentos =
        new ArrayList<>(List.of(ejecutable, script));
        argumentos.addAll(parametros);
        ProcessBuilder pb = 
        new ProcessBuilder(argumentos);
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);
        Path salida = null;
        Process process = null;
        try {
            salida = Files.createTempFile("investia",".json");
            pb.redirectOutput(salida.toFile());
            process = pb.start();
            
            
            if (!process.waitFor(20,TimeUnit.SECONDS)) {
                process.destroyForcibly();
                throw new ResponseStatusException(HttpStatus.GATEWAY_TIMEOUT, "El script superó el tiempo esperado");
            } 
            int codigo = process.exitValue();
            if (codigo == 3) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticker no encontrado");
            }
            if(codigo != 0) {
                throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Falló el script");
            }
            String jsonString = Files.readString(salida);
            jsonNode = mapper.readTree(jsonString);
        } catch (InterruptedException e) {
            process.destroyForcibly();
            Thread.currentThread().interrupt();
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Ejecución interrumpida", e);
        } catch (JacksonException e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "El script devolvió un JSON no válido", e);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al ejecutar el script", e);
        } finally {
            if (salida != null) {
                salida.toFile().delete();
            }
        }
        return jsonNode;
    }
}
