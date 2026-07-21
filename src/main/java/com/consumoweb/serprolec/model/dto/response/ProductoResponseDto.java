package com.consumoweb.serprolec.model.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ProductoResponseDto {

	private Long idProducto;
	private String codigoProducto;
	private String nombreProducto;
	private String descripcion;
	private CategoriaResponseDto fkCategoriaEntity = new CategoriaResponseDto();
	private BigDecimal precioCompra;
	private BigDecimal precioVenta;
	private Integer stockActual;
	private Integer stockMinimo;
	private String estado;
	private LocalDateTime fechaRegistro;
}
