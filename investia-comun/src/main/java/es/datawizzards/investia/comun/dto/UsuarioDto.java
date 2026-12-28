package es.datawizzards.investia.comun.dto;

import java.time.LocalDate;

public record UsuarioDto(Integer idUsuario, String nombre, LocalDate fechaRegistro) {

}
