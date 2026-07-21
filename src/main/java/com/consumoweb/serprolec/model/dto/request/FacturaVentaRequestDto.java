package com.consumoweb.serprolec.model.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.consumoweb.serprolec.model.dto.response.ClienteResponseDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;

import lombok.Data;

@Data
public class FacturaVentaRequestDto {

	private String numeroFactura;
	private LocalDate fechaFactura;
	private ClienteResponseDto fkClienteEntity = new ClienteResponseDto();
	private UsuarioResponseDto fkUsuarioEntity = new UsuarioResponseDto();
	private BigDecimal subtotal;
	private BigDecimal iva;
	private BigDecimal total;
	private String estado;
}
