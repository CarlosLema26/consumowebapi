package com.consumoweb.serprolec.model.dto.request;

import java.math.BigDecimal;

import com.consumoweb.serprolec.model.dto.response.CategoriaResponseDto;

import lombok.Data;

@Data
public class ProductoRequestDto {

	private String codigoProducto;
	private String nombreProducto;
	private String descripcion;
	private CategoriaResponseDto fkCategoriaEntity = new CategoriaResponseDto();
	private BigDecimal precioCompra;
	private BigDecimal precioVenta;
	private Integer stockActual;
	private Integer stockMinimo;
	private String estado;
}
