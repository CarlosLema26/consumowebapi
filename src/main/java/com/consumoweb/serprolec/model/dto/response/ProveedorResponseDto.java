package com.consumoweb.serprolec.model.dto.response;

import lombok.Data;

@Data
public class ProveedorResponseDto {

	private Long idProveedor;
	private String nombreProveedor;
	private String ruc;
	private String direccion;
	private String telefono;
	private String correo;
	private String estado;
}
