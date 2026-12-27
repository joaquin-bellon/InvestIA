package es.datawizzards.investia.api.controlador;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import es.datawizzards.investia.api.servicio.ActivoFinancieroServicio;
import es.datawizzards.investia.comun.modelo.ActivoFinanciero;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/activos")
public class ActivoFinancieroControlador {

	private final ActivoFinancieroServicio activoFinancieroServicio;

	public ActivoFinancieroControlador(ActivoFinancieroServicio activoFinancieroServicio) {
		this.activoFinancieroServicio = activoFinancieroServicio;
	}

	@GetMapping
	public List<ActivoFinanciero> listarActivosFinancieros() {
		return activoFinancieroServicio.listarActivosFinancieros();
	}

	@GetMapping("/{id}")
	public ActivoFinanciero buscarActivoFinancieroId(@PathVariable Integer id) {
		return activoFinancieroServicio.buscarActivoFinanciero(id);
	}

	@GetMapping("/ticker/{ticker}")
	public ActivoFinanciero buscarActivoFinancieroTicker(@PathVariable String ticker) {
		return activoFinancieroServicio.buscarActivoFinancieroPorTicker(ticker);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ActivoFinanciero crearActivoFinanciero(@RequestBody ActivoFinanciero activoFinanciero) {
		return activoFinancieroServicio.crearActivoFinanciero(activoFinanciero);
	}

}
