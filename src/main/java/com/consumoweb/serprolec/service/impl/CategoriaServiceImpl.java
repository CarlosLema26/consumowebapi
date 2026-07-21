package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.CategoriaRequestDto;
import com.consumoweb.serprolec.model.dto.response.CategoriaResponseDto;
import com.consumoweb.serprolec.service.ICategoriaService;

@Service
public class CategoriaServiceImpl implements ICategoriaService {

	private final WebClient webClient;

	public CategoriaServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<CategoriaResponseDto> listarCategoria() {
		return webClient.get().uri("/Categoria").retrieve()
				.bodyToFlux(CategoriaResponseDto.class).collectList().block();
	}

	@Override
	public CategoriaResponseDto buscarCategoriaPorId(Long id) {
		return webClient.get().uri("/Categoria/{id}", id).retrieve()
				.bodyToMono(CategoriaResponseDto.class).block();
	}

	@Override
	public CategoriaResponseDto guardarCategoria(CategoriaRequestDto categoria) {
		return webClient.post().uri("/Categoria").bodyValue(categoria).retrieve()
				.bodyToMono(CategoriaResponseDto.class).block();
	}

	@Override
	public CategoriaResponseDto actualizarCategoria(Long id, CategoriaRequestDto categoria) {
		return webClient.put().uri("/Categoria/{id}", id).bodyValue(categoria).retrieve()
				.bodyToMono(CategoriaResponseDto.class).block();
	}

	@Override
	public void eliminarCategoria(Long id) {
		webClient.delete().uri("/Categoria/{id}", id).retrieve().toBodilessEntity().block();
	}

}
