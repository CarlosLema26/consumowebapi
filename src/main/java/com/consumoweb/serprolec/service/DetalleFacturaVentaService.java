package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.DetalleFacturaVentaDto;

@Service
public class DetalleFacturaVentaService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public DetalleFacturaVentaService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/DetalleFacturaVenta";
	}

	public List<DetalleFacturaVentaDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<DetalleFacturaVentaDto>>() {}).getBody();
	}

	public DetalleFacturaVentaDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", DetalleFacturaVentaDto.class, id);
	}

	public DetalleFacturaVentaDto guardar(DetalleFacturaVentaDto detalle) {
		return restTemplate.postForObject(baseUrl, detalle, DetalleFacturaVentaDto.class);
	}

	public DetalleFacturaVentaDto actualizar(Long id, DetalleFacturaVentaDto detalle) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(detalle), DetalleFacturaVentaDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
