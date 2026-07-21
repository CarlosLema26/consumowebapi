package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaCompraResponseDto;

public interface IDetalleFacturaCompraService {

	List<DetalleFacturaCompraResponseDto> listarDetalleFacturaCompra();

	DetalleFacturaCompraResponseDto buscarDetalleFacturaCompraPorId(Long id);

	DetalleFacturaCompraResponseDto guardarDetalleFacturaCompra(DetalleFacturaCompraRequestDto detalle);

	DetalleFacturaCompraResponseDto actualizarDetalleFacturaCompra(Long id, DetalleFacturaCompraRequestDto detalle);

	void eliminarDetalleFacturaCompra(Long id);

}
