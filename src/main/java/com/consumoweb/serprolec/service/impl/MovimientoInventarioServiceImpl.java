package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.MovimientoInventarioRequestDto;
import com.consumoweb.serprolec.model.dto.response.MovimientoInventarioResponseDto;
import com.consumoweb.serprolec.service.IMovimientoInventarioService;

@Service
public class MovimientoInventarioServiceImpl implements IMovimientoInventarioService {

	private final WebClient webClient;

	public MovimientoInventarioServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<MovimientoInventarioResponseDto> listarMovimientoInventario() {
		return webClient.get().uri("/MovimientoInventario").retrieve()
				.bodyToFlux(MovimientoInventarioResponseDto.class).collectList().block();
	}

	@Override
	public MovimientoInventarioResponseDto buscarMovimientoInventarioPorId(Long id) {
		return webClient.get().uri("/MovimientoInventario/{id}", id).retrieve()
				.bodyToMono(MovimientoInventarioResponseDto.class).block();
	}

	@Override
	public MovimientoInventarioResponseDto guardarMovimientoInventario(MovimientoInventarioRequestDto movimiento) {
		return webClient.post().uri("/MovimientoInventario").bodyValue(movimiento).retrieve()
				.bodyToMono(MovimientoInventarioResponseDto.class).block();
	}

	@Override
	public MovimientoInventarioResponseDto actualizarMovimientoInventario(Long id, MovimientoInventarioRequestDto movimiento) {
		return webClient.put().uri("/MovimientoInventario/{id}", id).bodyValue(movimiento).retrieve()
				.bodyToMono(MovimientoInventarioResponseDto.class).block();
	}

	@Override
	public void eliminarMovimientoInventario(Long id) {
		webClient.delete().uri("/MovimientoInventario/{id}", id).retrieve().toBodilessEntity().block();
	}

}
