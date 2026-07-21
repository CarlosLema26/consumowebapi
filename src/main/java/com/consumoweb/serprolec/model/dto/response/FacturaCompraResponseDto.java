package com.consumoweb.serprolec.model.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class FacturaCompraResponseDto {

	private Long idFacturaCompra;
	private String numeroFactura;
	private LocalDate fechaFactura;
	private ProveedorResponseDto fkProveedorEntity = new ProveedorResponseDto();
	private UsuarioResponseDto fkUsuarioEntity = new UsuarioResponseDto();
	private BigDecimal subtotal;
	private BigDecimal iva;
	private BigDecimal total;
	private String estado;
	private LocalDateTime fechaRegistro;
}
