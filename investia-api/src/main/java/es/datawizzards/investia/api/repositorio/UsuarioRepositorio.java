package es.datawizzards.investia.api.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import es.datawizzards.investia.comun.modelo.Usuario;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {

	boolean existsByNombre(String nombre);

}
