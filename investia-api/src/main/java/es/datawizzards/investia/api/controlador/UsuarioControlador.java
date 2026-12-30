package es.datawizzards.investia.api.controlador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;

import es.datawizzards.investia.api.servicio.UsuarioServicio;
import es.datawizzards.investia.comun.dto.RegistroDto;
import es.datawizzards.investia.comun.dto.UsuarioDto;

@RestController
@RequestMapping("/usuarios")	
public class UsuarioControlador {

	private final UsuarioServicio usuarioServicio;

	public UsuarioControlador(UsuarioServicio usuarioServicio) {
		this.usuarioServicio = usuarioServicio;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public UsuarioDto registrarUsuario(@RequestBody RegistroDto registro) {
		return usuarioServicio.registrarUsuario(registro);
	}

	@PostMapping("/login")
	public UsuarioDto login(@RequestBody RegistroDto registro) {
		return usuarioServicio.login(registro);
	}
	
}
