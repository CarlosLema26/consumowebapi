package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaVentaResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaVentaService;

@Service
public class DetalleFacturaVentaServiceImpl implements IDetalleFacturaVentaService {

	private final WebClient webClient;

	public DetalleFacturaVentaServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<DetalleFacturaVentaResponseDto> listarDetalleFacturaVenta() {
		return webClient.get().uri("/DetalleFacturaVenta").retrieve()
				.bodyToFlux(DetalleFacturaVentaResponseDto.class).collectList().block();
	}

	@Override
	public List<DetalleFacturaVentaResponseDto> listarPorFactura(Long idFacturaVenta) {
		try {
			return webClient.get().uri("/DetalleFacturaVenta/factura/{id}", idFacturaVenta).retrieve()
					.bodyToFlux(DetalleFacturaVentaResponseDto.class).collectList().block();
		} catch (WebClientResponseException.NotFound ex) {
			// La API aun no expone la consulta por factura.
			return List.of();
		}
	}

	@Override
	public DetalleFacturaVentaResponseDto buscarDetalleFacturaVentaPorId(Long id) {
		return webClient.get().uri("/DetalleFacturaVenta/{id}", id).retrieve()
				.bodyToMono(DetalleFacturaVentaResponseDto.class).block();
	}

	@Override
	public DetalleFacturaVentaResponseDto guardarDetalleFacturaVenta(DetalleFacturaVentaRequestDto detalle) {
		return webClient.post().uri("/DetalleFacturaVenta").bodyValue(detalle).retrieve()
				.bodyToMono(DetalleFacturaVentaResponseDto.class).block();
	}

	@Override
	public DetalleFacturaVentaResponseDto actualizarDetalleFacturaVenta(Long id, DetalleFacturaVentaRequestDto detalle) {
		return webClient.put().uri("/DetalleFacturaVenta/{id}", id).bodyValue(detalle).retrieve()
				.bodyToMono(DetalleFacturaVentaResponseDto.class).block();
	}

	@Override
	public void eliminarDetalleFacturaVenta(Long id) {
		webClient.delete().uri("/DetalleFacturaVenta/{id}", id).retrieve().toBodilessEntity().block();
	}

}
