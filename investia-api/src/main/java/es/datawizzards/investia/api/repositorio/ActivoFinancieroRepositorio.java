package es.datawizzards.investia.api.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import es.datawizzards.investia.comun.modelo.ActivoFinanciero;
import java.util.Optional;

public interface ActivoFinancieroRepositorio extends JpaRepository<ActivoFinanciero, Integer> {

	boolean existsByTicker(String ticker);

	Optional<ActivoFinanciero> findByTicker(String ticker);

}
