package com.consumoweb.serprolec.model.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class DetalleFacturaVentaResponseDto {

	private Long idDetalleFacturaVenta;
	private ProductoResponseDto fkProductoEntity = new ProductoResponseDto();
	private FacturaVentaResponseDto fkFacturaVentaEntity = new FacturaVentaResponseDto();
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
}
