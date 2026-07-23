package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.VentaLineaDto;
import com.consumoweb.serprolec.model.dto.request.VentaRegistroDto;
import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;

public interface IRegistroVentaService {

	/**
	 * Registra la cabecera de la factura y a continuacion cada una de sus lineas.
	 * El backend valida el stock al guardar cada detalle.
	 *
	 * @param venta     cabecera y lineas capturadas en la pantalla
	 * @param idUsuario usuario logueado, tomado de la sesion
	 * @return la factura de venta creada
	 */
	FacturaVentaResponseDto registrarVenta(VentaRegistroDto venta, Long idUsuario);

	/**
	 * Agrega lineas a una factura de venta ya existente. Solo guarda los detalles
	 * (el backend valida stock al hacerlo); el recalculo de los totales de la
	 * factura es responsabilidad del backend, porque actualizar la factura desde
	 * aqui borraria sus detalles por orphanRemoval.
	 *
	 * @param idFacturaVenta factura destino
	 * @param lineas         lineas capturadas en la pantalla de nuevo detalle
	 * @return la factura de venta (con los totales que tenga el backend)
	 */
	FacturaVentaResponseDto agregarDetalles(Long idFacturaVenta, List<VentaLineaDto> lineas);
}
