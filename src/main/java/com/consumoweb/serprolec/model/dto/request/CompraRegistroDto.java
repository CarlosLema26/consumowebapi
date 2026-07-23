package com.consumoweb.serprolec.model.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;

/**
 * Compra completa (cabecera + lineas) enviada desde la pantalla de registro.
 * El idUsuario no viaja en este DTO: se toma de la sesion en el controlador.
 */
@Data
public class CompraRegistroDto {

	private String numeroFactura;
	private LocalDate fechaFactura;
	private Long idProveedor;
	private BigDecimal subtotal;
	private BigDecimal iva;
	private BigDecimal total;
	private String estado;
	private List<CompraLineaDto> lineas = new ArrayList<>();
}
