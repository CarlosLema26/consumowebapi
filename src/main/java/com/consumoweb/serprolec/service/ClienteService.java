package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.ClienteDto;

@Service
public class ClienteService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public ClienteService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/Cliente";
	}

	public List<ClienteDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<ClienteDto>>() {}).getBody();
	}

	public ClienteDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", ClienteDto.class, id);
	}

	public ClienteDto guardar(ClienteDto cliente) {
		return restTemplate.postForObject(baseUrl, cliente, ClienteDto.class);
	}

	public ClienteDto actualizar(Long id, ClienteDto cliente) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(cliente), ClienteDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
