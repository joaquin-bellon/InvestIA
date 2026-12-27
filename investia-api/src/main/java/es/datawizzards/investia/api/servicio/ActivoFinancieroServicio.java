package es.datawizzards.investia.api.servicio;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import es.datawizzards.investia.api.repositorio.ActivoFinancieroRepositorio;
import es.datawizzards.investia.comun.modelo.ActivoFinanciero;
import java.util.Optional;

@Service
public class ActivoFinancieroServicio {

	private final ActivoFinancieroRepositorio activoFinancieroRepositorio;

	public ActivoFinancieroServicio(ActivoFinancieroRepositorio activoFinancieroRepositorio) {
		this.activoFinancieroRepositorio = activoFinancieroRepositorio;
	}

	public List<ActivoFinanciero> listarActivosFinancieros() {
		return activoFinancieroRepositorio.findAll();
	}

	public ActivoFinanciero buscarActivoFinanciero(Integer idActivo) {
		Optional<ActivoFinanciero> activoFinanciero = activoFinancieroRepositorio.findById(idActivo);
		if (activoFinanciero.isPresent()) {
			return activoFinanciero.get();
		} else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Activo financiero no encontrado");
		}
	}

	public ActivoFinanciero buscarActivoFinancieroPorTicker(String ticker) {
		Optional<ActivoFinanciero> activoFinanciero = activoFinancieroRepositorio.findByTicker(ticker);
		if (activoFinanciero.isPresent()) {
			return activoFinanciero.get();
		} else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Activo financiero no encontrado");
		}
	}

	public ActivoFinanciero crearActivoFinanciero(ActivoFinanciero activoFinanciero) {
		if (activoFinancieroRepositorio.existsByTicker(activoFinanciero.getTicker())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "El ticker ya existe");
		}
		return activoFinancieroRepositorio.save(activoFinanciero);
	}

}
