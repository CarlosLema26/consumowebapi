package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.RolRequestDto;
import com.consumoweb.serprolec.model.dto.response.RolResponseDto;
import com.consumoweb.serprolec.service.IRolService;

@Service
public class RolServiceImpl implements IRolService {

	private final WebClient webClient;

	public RolServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<RolResponseDto> listarRol() {
		return webClient.get().uri("/Rol").retrieve()
				.bodyToFlux(RolResponseDto.class).collectList().block();
	}

	@Override
	public RolResponseDto buscarRolPorId(Long id) {
		return webClient.get().uri("/Rol/{id}", id).retrieve()
				.bodyToMono(RolResponseDto.class).block();
	}

	@Override
	public RolResponseDto guardarRol(RolRequestDto rol) {
		return webClient.post().uri("/Rol").bodyValue(rol).retrieve()
				.bodyToMono(RolResponseDto.class).block();
	}

	@Override
	public RolResponseDto actualizarRol(Long id, RolRequestDto rol) {
		return webClient.put().uri("/Rol/{id}", id).bodyValue(rol).retrieve()
				.bodyToMono(RolResponseDto.class).block();
	}

	@Override
	public void eliminarRol(Long id) {
		webClient.delete().uri("/Rol/{id}", id).retrieve().toBodilessEntity().block();
	}

}
