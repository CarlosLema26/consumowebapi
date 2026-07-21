package com.consumoweb.serprolec.model.dto.request;

import java.math.BigDecimal;

import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;
import com.consumoweb.serprolec.model.dto.response.ProductoResponseDto;

import lombok.Data;

@Data
public class DetalleFacturaVentaRequestDto {

	private ProductoResponseDto fkProductoEntity = new ProductoResponseDto();
	private FacturaVentaResponseDto fkFacturaVentaEntity = new FacturaVentaResponseDto();
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
}
