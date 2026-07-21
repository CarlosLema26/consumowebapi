package com.consumoweb.serprolec.model.dto.request;

import java.math.BigDecimal;

import com.consumoweb.serprolec.model.dto.response.FacturaCompraResponseDto;
import com.consumoweb.serprolec.model.dto.response.ProductoResponseDto;

import lombok.Data;

@Data
public class DetalleFacturaCompraRequestDto {

	private ProductoResponseDto fkProductoEntity = new ProductoResponseDto();
	private FacturaCompraResponseDto fkFacturaCompraEntity = new FacturaCompraResponseDto();
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;
}
