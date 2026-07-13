package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.ProveedorDto;

@Service
public class ProveedorService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public ProveedorService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/Proveedor";
	}

	public List<ProveedorDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<ProveedorDto>>() {}).getBody();
	}

	public ProveedorDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", ProveedorDto.class, id);
	}

	public ProveedorDto guardar(ProveedorDto proveedor) {
		return restTemplate.postForObject(baseUrl, proveedor, ProveedorDto.class);
	}

	public ProveedorDto actualizar(Long id, ProveedorDto proveedor) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(proveedor), ProveedorDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
