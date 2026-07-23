package com.consumoweb.serprolec.model.dto.response;

import lombok.Data;

@Data
public class LoginResponseDto {

	private Long idUsuario;
	private String nombres;
	private String apellidos;
	private String nombreUsuario;
	private String correo;
	private String rol;
	private String estado;
}
