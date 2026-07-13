package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.ProductoDto;

@Service
public class ProductoService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public ProductoService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/Producto";
	}

	public List<ProductoDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<ProductoDto>>() {}).getBody();
	}

	public ProductoDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", ProductoDto.class, id);
	}

	public ProductoDto guardar(ProductoDto producto) {
		return restTemplate.postForObject(baseUrl, producto, ProductoDto.class);
	}

	public ProductoDto actualizar(Long id, ProductoDto producto) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(producto), ProductoDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
