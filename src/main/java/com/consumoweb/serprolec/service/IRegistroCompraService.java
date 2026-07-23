package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.CompraLineaDto;
import com.consumoweb.serprolec.model.dto.request.CompraRegistroDto;
import com.consumoweb.serprolec.model.dto.response.FacturaCompraResponseDto;

public interface IRegistroCompraService {

	/**
	 * Registra la cabecera de la factura de compra y a continuacion cada una de
	 * sus lineas. El backend suma el stock al guardar cada detalle.
	 *
	 * @param compra    cabecera y lineas capturadas en la pantalla
	 * @param idUsuario usuario logueado, tomado de la sesion
	 * @return la factura de compra creada
	 */
	FacturaCompraResponseDto registrarCompra(CompraRegistroDto compra, Long idUsuario);

	/**
	 * Agrega lineas a una factura de compra ya existente. Solo guarda los
	 * detalles (el backend suma stock al hacerlo); el recalculo de los totales de
	 * la factura es responsabilidad del backend, porque actualizar la factura
	 * desde aqui borraria sus detalles por orphanRemoval.
	 *
	 * @param idFacturaCompra factura destino
	 * @param lineas          lineas capturadas en la pantalla de nuevo detalle
	 * @return la factura de compra (con los totales que tenga el backend)
	 */
	FacturaCompraResponseDto agregarDetalles(Long idFacturaCompra, List<CompraLineaDto> lineas);
}
