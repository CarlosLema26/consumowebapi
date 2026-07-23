package com.consumoweb.serprolec.model.dto.request;

import lombok.Data;

@Data
public class LoginRequestDto {

	private String nombreUsuario;
	private String contrasena;
}
