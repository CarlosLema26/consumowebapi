package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.FacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;

public interface IFacturaVentaService {

	List<FacturaVentaResponseDto> listarFacturaVenta();

	FacturaVentaResponseDto buscarFacturaVentaPorId(Long id);

	FacturaVentaResponseDto guardarFacturaVenta(FacturaVentaRequestDto facturaVenta);

	FacturaVentaResponseDto actualizarFacturaVenta(Long id, FacturaVentaRequestDto facturaVenta);

	void eliminarFacturaVenta(Long id);

	/**
	 * Anula la factura: el backend devuelve el stock de sus productos mediante
	 * movimientos de reverso y deja la factura en estado ANULADA (no la borra).
	 */
	FacturaVentaResponseDto anularFacturaVenta(Long id);

}
