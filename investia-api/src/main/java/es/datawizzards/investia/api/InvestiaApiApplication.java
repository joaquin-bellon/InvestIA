package es.datawizzards.investia.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan("es.datawizzards.investia.comun.modelo")
public class InvestiaApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(InvestiaApiApplication.class, args);
	}

}
