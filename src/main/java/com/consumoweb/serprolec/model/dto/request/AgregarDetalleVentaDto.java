package com.consumoweb.serprolec.model.dto.request;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

/**
 * Lote de lineas que se agregan a una factura de venta ya existente,
 * desde la pantalla de "nuevo detalle".
 */
@Data
public class AgregarDetalleVentaDto {

	private Long idFacturaVenta;
	private List<VentaLineaDto> lineas = new ArrayList<>();
}
