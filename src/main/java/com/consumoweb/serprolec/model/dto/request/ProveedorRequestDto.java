package com.consumoweb.serprolec.model.dto.request;

import lombok.Data;

@Data
public class ProveedorRequestDto {

	private String nombreProveedor;
	private String ruc;
	private String direccion;
	private String telefono;
	private String correo;
	private String estado;
}
