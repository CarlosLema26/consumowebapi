package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.FacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.FacturaCompraResponseDto;

public interface IFacturaCompraService {

	List<FacturaCompraResponseDto> listarFacturaCompra();

	FacturaCompraResponseDto buscarFacturaCompraPorId(Long id);

	FacturaCompraResponseDto guardarFacturaCompra(FacturaCompraRequestDto facturaCompra);

	FacturaCompraResponseDto actualizarFacturaCompra(Long id, FacturaCompraRequestDto facturaCompra);

	void eliminarFacturaCompra(Long id);

	/**
	 * Anula la factura: el backend revierte el stock que habia ingresado mediante
	 * movimientos de reverso y deja la factura en estado ANULADA (no la borra).
	 */
	FacturaCompraResponseDto anularFacturaCompra(Long id);

}
