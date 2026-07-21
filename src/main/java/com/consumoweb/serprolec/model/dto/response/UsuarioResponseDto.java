package com.consumoweb.serprolec.model.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UsuarioResponseDto {

	private Long idUsuario;
	private String nombres;
	private String apellidos;
	private String nombreUsuario;
	private String contrasena;
	private String correo;
	private String telefono;
	private RolResponseDto fkRolEntity = new RolResponseDto();
	private String estado;
	private LocalDateTime fechaCreacion;
}
