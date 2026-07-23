package com.consumoweb.serprolec.model.dto.request;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

/**
 * Lote de lineas que se agregan a una factura de compra ya existente,
 * desde la pantalla de "nuevo detalle".
 */
@Data
public class AgregarDetalleCompraDto {

	private Long idFacturaCompra;
	private List<CompraLineaDto> lineas = new ArrayList<>();
}
