package com.consumoweb.serprolec.model.dto.response;

import lombok.Data;

@Data
public class CategoriaResponseDto {

	private Long idCategoria;
	private String nombreCategoria;
	private String descripcion;
	private String estado;
}
