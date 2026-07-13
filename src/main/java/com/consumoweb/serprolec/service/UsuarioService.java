package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.UsuarioDto;

@Service
public class UsuarioService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public UsuarioService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/Usuario";
	}

	public List<UsuarioDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<UsuarioDto>>() {}).getBody();
	}

	public UsuarioDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", UsuarioDto.class, id);
	}

	public UsuarioDto guardar(UsuarioDto usuario) {
		return restTemplate.postForObject(baseUrl, usuario, UsuarioDto.class);
	}

	public UsuarioDto actualizar(Long id, UsuarioDto usuario) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(usuario), UsuarioDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
