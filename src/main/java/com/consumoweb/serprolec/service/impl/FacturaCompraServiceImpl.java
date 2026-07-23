package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.FacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.FacturaCompraResponseDto;
import com.consumoweb.serprolec.service.IFacturaCompraService;

@Service
public class FacturaCompraServiceImpl implements IFacturaCompraService {

	private final WebClient webClient;

	public FacturaCompraServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<FacturaCompraResponseDto> listarFacturaCompra() {
		return webClient.get().uri("/FacturaCompra").retrieve()
				.bodyToFlux(FacturaCompraResponseDto.class).collectList().block();
	}

	@Override
	public FacturaCompraResponseDto buscarFacturaCompraPorId(Long id) {
		return webClient.get().uri("/FacturaCompra/{id}", id).retrieve()
				.bodyToMono(FacturaCompraResponseDto.class).block();
	}

	@Override
	public FacturaCompraResponseDto guardarFacturaCompra(FacturaCompraRequestDto facturaCompra) {
		return webClient.post().uri("/FacturaCompra").bodyValue(facturaCompra).retrieve()
				.bodyToMono(FacturaCompraResponseDto.class).block();
	}

	@Override
	public FacturaCompraResponseDto actualizarFacturaCompra(Long id, FacturaCompraRequestDto facturaCompra) {
		return webClient.put().uri("/FacturaCompra/{id}", id).bodyValue(facturaCompra).retrieve()
				.bodyToMono(FacturaCompraResponseDto.class).block();
	}

	@Override
	public void eliminarFacturaCompra(Long id) {
		webClient.delete().uri("/FacturaCompra/{id}", id).retrieve().toBodilessEntity().block();
	}

	@Override
	public FacturaCompraResponseDto anularFacturaCompra(Long id) {
		return webClient.patch().uri("/FacturaCompra/{id}/anular", id).retrieve()
				.bodyToMono(FacturaCompraResponseDto.class).block();
	}

}
