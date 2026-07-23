package com.consumoweb.serprolec.model.dto.request;

import java.math.BigDecimal;

import lombok.Data;

/**
 * Linea de producto capturada en la pantalla de registro de compra.
 */
@Data
public class CompraLineaDto {

	private Long idProducto;
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
}
