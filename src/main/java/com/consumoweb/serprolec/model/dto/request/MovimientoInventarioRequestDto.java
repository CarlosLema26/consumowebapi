package com.consumoweb.serprolec.model.dto.request;

import com.consumoweb.serprolec.model.dto.response.ProductoResponseDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;

import lombok.Data;

@Data
public class MovimientoInventarioRequestDto {

	private ProductoResponseDto fkProductoEntity = new ProductoResponseDto();
	private UsuarioResponseDto fkUsuarioEntity = new UsuarioResponseDto();
	private String tipoMovimiento;
	private Integer cantidad;
	private Integer stockAnterior;
	private Integer stockNuevo;
	private String referencia;
	private String observacion;
}
