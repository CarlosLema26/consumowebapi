package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaCompraResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaCompraService;

@Service
public class DetalleFacturaCompraServiceImpl implements IDetalleFacturaCompraService {

	private final WebClient webClient;

	public DetalleFacturaCompraServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<DetalleFacturaCompraResponseDto> listarDetalleFacturaCompra() {
		return webClient.get().uri("/DetalleFacturaCompra").retrieve()
				.bodyToFlux(DetalleFacturaCompraResponseDto.class).collectList().block();
	}

	@Override
	public List<DetalleFacturaCompraResponseDto> listarPorFactura(Long idFacturaCompra) {
		try {
			return webClient.get().uri("/DetalleFacturaCompra/factura/{id}", idFacturaCompra).retrieve()
					.bodyToFlux(DetalleFacturaCompraResponseDto.class).collectList().block();
		} catch (WebClientResponseException.NotFound ex) {
			// La API aun no expone la consulta por factura.
			return List.of();
		}
	}

	@Override
	public DetalleFacturaCompraResponseDto buscarDetalleFacturaCompraPorId(Long id) {
		return webClient.get().uri("/DetalleFacturaCompra/{id}", id).retrieve()
				.bodyToMono(DetalleFacturaCompraResponseDto.class).block();
	}

	@Override
	public DetalleFacturaCompraResponseDto guardarDetalleFacturaCompra(DetalleFacturaCompraRequestDto detalle) {
		return webClient.post().uri("/DetalleFacturaCompra").bodyValue(detalle).retrieve()
				.bodyToMono(DetalleFacturaCompraResponseDto.class).block();
	}

	@Override
	public DetalleFacturaCompraResponseDto actualizarDetalleFacturaCompra(Long id, DetalleFacturaCompraRequestDto detalle) {
		return webClient.put().uri("/DetalleFacturaCompra/{id}", id).bodyValue(detalle).retrieve()
				.bodyToMono(DetalleFacturaCompraResponseDto.class).block();
	}

	@Override
	public void eliminarDetalleFacturaCompra(Long id) {
		webClient.delete().uri("/DetalleFacturaCompra/{id}", id).retrieve().toBodilessEntity().block();
	}

}
