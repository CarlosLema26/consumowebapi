package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.FacturaVentaDto;

@Service
public class FacturaVentaService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public FacturaVentaService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/FacturaVenta";
	}

	public List<FacturaVentaDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<FacturaVentaDto>>() {}).getBody();
	}

	public FacturaVentaDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", FacturaVentaDto.class, id);
	}

	public FacturaVentaDto guardar(FacturaVentaDto facturaVenta) {
		return restTemplate.postForObject(baseUrl, facturaVenta, FacturaVentaDto.class);
	}

	public FacturaVentaDto actualizar(Long id, FacturaVentaDto facturaVenta) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(facturaVenta), FacturaVentaDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
