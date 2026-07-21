package com.consumoweb.serprolec.model.dto.request;

import lombok.Data;

@Data
public class ClienteRequestDto {

	private String nombres;
	private String apellidos;
	private String cedulaRuc;
	private String direccion;
	private String telefono;
	private String correo;
	private String estado;
}
