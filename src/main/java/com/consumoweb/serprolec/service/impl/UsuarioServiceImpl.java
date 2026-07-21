package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.UsuarioRequestDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;
import com.consumoweb.serprolec.service.IUsuarioService;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

	private final WebClient webClient;

	public UsuarioServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<UsuarioResponseDto> listarUsuario() {
		return webClient.get().uri("/Usuario").retrieve()
				.bodyToFlux(UsuarioResponseDto.class).collectList().block();
	}

	@Override
	public UsuarioResponseDto buscarUsuarioPorId(Long id) {
		return webClient.get().uri("/Usuario/{id}", id).retrieve()
				.bodyToMono(UsuarioResponseDto.class).block();
	}

	@Override
	public UsuarioResponseDto guardarUsuario(UsuarioRequestDto usuario) {
		return webClient.post().uri("/Usuario").bodyValue(usuario).retrieve()
				.bodyToMono(UsuarioResponseDto.class).block();
	}

	@Override
	public UsuarioResponseDto actualizarUsuario(Long id, UsuarioRequestDto usuario) {
		return webClient.put().uri("/Usuario/{id}", id).bodyValue(usuario).retrieve()
				.bodyToMono(UsuarioResponseDto.class).block();
	}

	@Override
	public void eliminarUsuario(Long id) {
		webClient.delete().uri("/Usuario/{id}", id).retrieve().toBodilessEntity().block();
	}

}
