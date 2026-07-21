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

}
