package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaCompraResponseDto;

public interface IDetalleFacturaCompraService {

	List<DetalleFacturaCompraResponseDto> listarDetalleFacturaCompra();

	/**
	 * Detalles de una factura concreta. Si la API todavia no expone el endpoint
	 * por factura, devuelve una lista vacia en lugar de propagar el error.
	 */
	List<DetalleFacturaCompraResponseDto> listarPorFactura(Long idFacturaCompra);

	DetalleFacturaCompraResponseDto buscarDetalleFacturaCompraPorId(Long id);

	DetalleFacturaCompraResponseDto guardarDetalleFacturaCompra(DetalleFacturaCompraRequestDto detalle);

	DetalleFacturaCompraResponseDto actualizarDetalleFacturaCompra(Long id, DetalleFacturaCompraRequestDto detalle);

	void eliminarDetalleFacturaCompra(Long id);

}
