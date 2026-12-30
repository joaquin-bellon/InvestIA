package es.datawizzards.investia.api.servicio;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import es.datawizzards.investia.api.repositorio.UsuarioRepositorio;
import es.datawizzards.investia.comun.dto.RegistroDto;
import es.datawizzards.investia.comun.dto.UsuarioDto;
import es.datawizzards.investia.comun.modelo.Usuario;

@Service
public class UsuarioServicio {

	private final UsuarioRepositorio usuarioRepositorio;
	private final BCryptPasswordEncoder cifrador = new BCryptPasswordEncoder();

	public UsuarioServicio(UsuarioRepositorio usuarioRepositorio) {
		this.usuarioRepositorio = usuarioRepositorio;
	}

	public UsuarioDto login(RegistroDto registro) {

		validarDatosRegistro(registro);
		Usuario encontrado = usuarioRepositorio.findByNombre(registro.nombre())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrectos"));

		if (!cifrador.matches(registro.contrasenia(), encontrado.getContrasenia())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrectos");
		}
		return convertiraUsuarioDto(encontrado);
	}

	public UsuarioDto registrarUsuario(RegistroDto registro) {

		validarDatosRegistro(registro);

		if (usuarioRepositorio.existsByNombre(registro.nombre())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "El nombre de usuario ya está en uso");
		}

		Usuario usuario = new Usuario();
		usuario.setNombre(registro.nombre());
		usuario.setContrasenia(cifrador.encode(registro.contrasenia()));
		usuario.setFechaRegistro(LocalDate.now());

		Usuario guardado = usuarioRepositorio.save(usuario);

		return convertiraUsuarioDto(guardado);
	}

	private void validarDatosRegistro(RegistroDto registro) {
		if (registro == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Los datos de registro no pueden ser nulos");
		}

		if (registro.nombre() == null || registro.nombre().isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre de usuario no puede estar vacío");
		}

		if (registro.contrasenia() == null || registro.contrasenia().isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña no puede estar vacía");
		}

		if (registro.nombre().length() > 100) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
					"El nombre de usuario no puede tener más de 100 caracteres");
		}

	}

	private UsuarioDto convertiraUsuarioDto(Usuario usuario) {
		return new UsuarioDto(usuario.getIdUsuario(), usuario.getNombre(), usuario.getFechaRegistro());
	}

	public Usuario buscarPorId(Integer idUsuario) {
		return usuarioRepositorio.findById(idUsuario)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
	}
}
