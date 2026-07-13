package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.RolDto;

@Service
public class RolService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public RolService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/Rol";
	}

	public List<RolDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<RolDto>>() {}).getBody();
	}

	public RolDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", RolDto.class, id);
	}

	public RolDto guardar(RolDto rol) {
		return restTemplate.postForObject(baseUrl, rol, RolDto.class);
	}

	public RolDto actualizar(Long id, RolDto rol) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(rol), RolDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
