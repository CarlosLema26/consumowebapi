package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaVentaResponseDto;

public interface IDetalleFacturaVentaService {

	List<DetalleFacturaVentaResponseDto> listarDetalleFacturaVenta();

	/**
	 * Detalles de una factura concreta. Si la API todavia no expone el endpoint
	 * por factura, devuelve una lista vacia en lugar de propagar el error.
	 */
	List<DetalleFacturaVentaResponseDto> listarPorFactura(Long idFacturaVenta);

	DetalleFacturaVentaResponseDto buscarDetalleFacturaVentaPorId(Long id);

	DetalleFacturaVentaResponseDto guardarDetalleFacturaVenta(DetalleFacturaVentaRequestDto detalle);

	DetalleFacturaVentaResponseDto actualizarDetalleFacturaVenta(Long id, DetalleFacturaVentaRequestDto detalle);

	void eliminarDetalleFacturaVenta(Long id);

}
