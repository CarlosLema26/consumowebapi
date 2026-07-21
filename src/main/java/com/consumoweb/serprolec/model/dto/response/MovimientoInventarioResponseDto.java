package com.consumoweb.serprolec.model.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class MovimientoInventarioResponseDto {

	private Long idMovimientoInventario;
	private ProductoResponseDto fkProductoEntity = new ProductoResponseDto();
	private UsuarioResponseDto fkUsuarioEntity = new UsuarioResponseDto();
	private String tipoMovimiento;
	private Integer cantidad;
	private Integer stockAnterior;
	private Integer stockNuevo;
	private String referencia;
	private String observacion;
	private LocalDateTime fechaMovimiento;
}
