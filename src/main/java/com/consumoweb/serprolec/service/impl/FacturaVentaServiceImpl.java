package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.FacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;
import com.consumoweb.serprolec.service.IFacturaVentaService;

@Service
public class FacturaVentaServiceImpl implements IFacturaVentaService {

	private final WebClient webClient;

	public FacturaVentaServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<FacturaVentaResponseDto> listarFacturaVenta() {
		return webClient.get().uri("/FacturaVenta").retrieve()
				.bodyToFlux(FacturaVentaResponseDto.class).collectList().block();
	}

	@Override
	public FacturaVentaResponseDto buscarFacturaVentaPorId(Long id) {
		return webClient.get().uri("/FacturaVenta/{id}", id).retrieve()
				.bodyToMono(FacturaVentaResponseDto.class).block();
	}

	@Override
	public FacturaVentaResponseDto guardarFacturaVenta(FacturaVentaRequestDto facturaVenta) {
		return webClient.post().uri("/FacturaVenta").bodyValue(facturaVenta).retrieve()
				.bodyToMono(FacturaVentaResponseDto.class).block();
	}

	@Override
	public FacturaVentaResponseDto actualizarFacturaVenta(Long id, FacturaVentaRequestDto facturaVenta) {
		return webClient.put().uri("/FacturaVenta/{id}", id).bodyValue(facturaVenta).retrieve()
				.bodyToMono(FacturaVentaResponseDto.class).block();
	}

	@Override
	public void eliminarFacturaVenta(Long id) {
		webClient.delete().uri("/FacturaVenta/{id}", id).retrieve().toBodilessEntity().block();
	}

	@Override
	public FacturaVentaResponseDto anularFacturaVenta(Long id) {
		return webClient.patch().uri("/FacturaVenta/{id}/anular", id).retrieve()
				.bodyToMono(FacturaVentaResponseDto.class).block();
	}

}
