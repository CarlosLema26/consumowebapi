package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.ProveedorRequestDto;
import com.consumoweb.serprolec.model.dto.response.ProveedorResponseDto;
import com.consumoweb.serprolec.service.IProveedorService;

@Service
public class ProveedorServiceImpl implements IProveedorService {

	private final WebClient webClient;

	public ProveedorServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<ProveedorResponseDto> listarProveedor() {
		return webClient.get().uri("/Proveedor").retrieve()
				.bodyToFlux(ProveedorResponseDto.class).collectList().block();
	}

	@Override
	public ProveedorResponseDto buscarProveedorPorId(Long id) {
		return webClient.get().uri("/Proveedor/{id}", id).retrieve()
				.bodyToMono(ProveedorResponseDto.class).block();
	}

	@Override
	public ProveedorResponseDto guardarProveedor(ProveedorRequestDto proveedor) {
		return webClient.post().uri("/Proveedor").bodyValue(proveedor).retrieve()
				.bodyToMono(ProveedorResponseDto.class).block();
	}

	@Override
	public ProveedorResponseDto actualizarProveedor(Long id, ProveedorRequestDto proveedor) {
		return webClient.put().uri("/Proveedor/{id}", id).bodyValue(proveedor).retrieve()
				.bodyToMono(ProveedorResponseDto.class).block();
	}

	@Override
	public void eliminarProveedor(Long id) {
		webClient.delete().uri("/Proveedor/{id}", id).retrieve().toBodilessEntity().block();
	}

}
