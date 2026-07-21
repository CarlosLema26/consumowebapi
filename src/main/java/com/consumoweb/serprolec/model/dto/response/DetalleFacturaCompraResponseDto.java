package com.consumoweb.serprolec.model.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class DetalleFacturaCompraResponseDto {

	private Long idDetalleFacturaCompra;
	private ProductoResponseDto fkProductoEntity = new ProductoResponseDto();
	private FacturaCompraResponseDto fkFacturaCompraEntity = new FacturaCompraResponseDto();
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
}
