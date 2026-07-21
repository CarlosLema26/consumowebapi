package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaVentaResponseDto;

public interface IDetalleFacturaVentaService {

	List<DetalleFacturaVentaResponseDto> listarDetalleFacturaVenta();

	DetalleFacturaVentaResponseDto buscarDetalleFacturaVentaPorId(Long id);

	DetalleFacturaVentaResponseDto guardarDetalleFacturaVenta(DetalleFacturaVentaRequestDto detalle);

	DetalleFacturaVentaResponseDto actualizarDetalleFacturaVenta(Long id, DetalleFacturaVentaRequestDto detalle);

	void eliminarDetalleFacturaVenta(Long id);

}
