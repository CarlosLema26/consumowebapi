package com.consumoweb.serprolec.model.dto.response;

import lombok.Data;

@Data
public class ClienteResponseDto {

	private Long idCliente;
	private String nombres;
	private String apellidos;
	private String cedulaRuc;
	private String direccion;
	private String telefono;
	private String correo;
	private String estado;
}
