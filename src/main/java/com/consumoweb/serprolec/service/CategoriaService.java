package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.CategoriaDto;

@Service
public class CategoriaService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public CategoriaService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/Categoria";
	}

	public List<CategoriaDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<CategoriaDto>>() {}).getBody();
	}

	public CategoriaDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", CategoriaDto.class, id);
	}

	public CategoriaDto guardar(CategoriaDto categoria) {
		return restTemplate.postForObject(baseUrl, categoria, CategoriaDto.class);
	}

	public CategoriaDto actualizar(Long id, CategoriaDto categoria) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(categoria), CategoriaDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
