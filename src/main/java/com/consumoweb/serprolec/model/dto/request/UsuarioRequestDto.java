package com.consumoweb.serprolec.model.dto.request;

import com.consumoweb.serprolec.model.dto.response.RolResponseDto;

import lombok.Data;

@Data
public class UsuarioRequestDto {

	private String nombres;
	private String apellidos;
	private String nombreUsuario;
	private String contrasena;
	private String correo;
	private String telefono;
	private RolResponseDto fkRolEntity = new RolResponseDto();
	private String estado;
}
