package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.MovimientoInventarioDto;

@Service
public class MovimientoInventarioService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public MovimientoInventarioService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/MovimientoInventario";
	}

	public List<MovimientoInventarioDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<MovimientoInventarioDto>>() {}).getBody();
	}

	public MovimientoInventarioDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", MovimientoInventarioDto.class, id);
	}

	public MovimientoInventarioDto guardar(MovimientoInventarioDto movimiento) {
		return restTemplate.postForObject(baseUrl, movimiento, MovimientoInventarioDto.class);
	}

	public MovimientoInventarioDto actualizar(Long id, MovimientoInventarioDto movimiento) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(movimiento), MovimientoInventarioDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
