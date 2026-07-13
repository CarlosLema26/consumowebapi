package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.FacturaCompraDto;

@Service
public class FacturaCompraService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public FacturaCompraService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/FacturaCompra";
	}

	public List<FacturaCompraDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<FacturaCompraDto>>() {}).getBody();
	}

	public FacturaCompraDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", FacturaCompraDto.class, id);
	}

	public FacturaCompraDto guardar(FacturaCompraDto facturaCompra) {
		return restTemplate.postForObject(baseUrl, facturaCompra, FacturaCompraDto.class);
	}

	public FacturaCompraDto actualizar(Long id, FacturaCompraDto facturaCompra) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(facturaCompra), FacturaCompraDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
