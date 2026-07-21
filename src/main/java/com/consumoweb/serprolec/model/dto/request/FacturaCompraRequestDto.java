package com.consumoweb.serprolec.model.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.consumoweb.serprolec.model.dto.response.ProveedorResponseDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;

import lombok.Data;

@Data
public class FacturaCompraRequestDto {

	private String numeroFactura;
	private LocalDate fechaFactura;
	private ProveedorResponseDto fkProveedorEntity = new ProveedorResponseDto();
	private UsuarioResponseDto fkUsuarioEntity = new UsuarioResponseDto();
	private BigDecimal subtotal;
	private BigDecimal iva;
	private BigDecimal total;
	private String estado;
}
