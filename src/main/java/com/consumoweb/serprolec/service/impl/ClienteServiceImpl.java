package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.ClienteRequestDto;
import com.consumoweb.serprolec.model.dto.response.ClienteResponseDto;
import com.consumoweb.serprolec.service.IClienteService;

@Service
public class ClienteServiceImpl implements IClienteService {

	private final WebClient webClient;

	public ClienteServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<ClienteResponseDto> listarCliente() {
		return webClient.get().uri("/Cliente").retrieve()
				.bodyToFlux(ClienteResponseDto.class).collectList().block();
	}

	@Override
	public ClienteResponseDto buscarClientePorId(Long id) {
		return webClient.get().uri("/Cliente/{id}", id).retrieve()
				.bodyToMono(ClienteResponseDto.class).block();
	}

	@Override
	public List<ClienteResponseDto> buscarClientePorNombres(String nombres) {
		return webClient.get().uri("/Cliente/buscar/{nombres}", nombres).retrieve()
				.bodyToFlux(ClienteResponseDto.class).collectList().block();
	}

	@Override
	public ClienteResponseDto guardarCliente(ClienteRequestDto cliente) {
		return webClient.post().uri("/Cliente").bodyValue(cliente).retrieve()
				.bodyToMono(ClienteResponseDto.class).block();
	}

	@Override
	public ClienteResponseDto actualizarCliente(Long id, ClienteRequestDto cliente) {
		return webClient.put().uri("/Cliente/{id}", id).bodyValue(cliente).retrieve()
				.bodyToMono(ClienteResponseDto.class).block();
	}

	@Override
	public void eliminarCliente(Long id) {
		webClient.delete().uri("/Cliente/{id}", id).retrieve().toBodilessEntity().block();
	}

}
