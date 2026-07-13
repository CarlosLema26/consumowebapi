package com.consumoweb.serprolec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.consumoweb.serprolec.dto.DetalleFacturaCompraDto;

@Service
public class DetalleFacturaCompraService {

	private final RestTemplate restTemplate;
	private final String baseUrl;

	public DetalleFacturaCompraService(RestTemplate restTemplate, @Value("${api.inventario.base-url}") String apiBaseUrl) {
		this.restTemplate = restTemplate;
		this.baseUrl = apiBaseUrl + "/DetalleFacturaCompra";
	}

	public List<DetalleFacturaCompraDto> listarTodos() {
		return restTemplate.exchange(baseUrl, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<DetalleFacturaCompraDto>>() {}).getBody();
	}

	public DetalleFacturaCompraDto buscarPorId(Long id) {
		return restTemplate.getForObject(baseUrl + "/{id}", DetalleFacturaCompraDto.class, id);
	}

	public DetalleFacturaCompraDto guardar(DetalleFacturaCompraDto detalle) {
		return restTemplate.postForObject(baseUrl, detalle, DetalleFacturaCompraDto.class);
	}

	public DetalleFacturaCompraDto actualizar(Long id, DetalleFacturaCompraDto detalle) {
		return restTemplate.exchange(baseUrl + "/{id}", HttpMethod.PUT,
				new HttpEntity<>(detalle), DetalleFacturaCompraDto.class, id).getBody();
	}

	public void eliminar(Long id) {
		restTemplate.delete(baseUrl + "/{id}", id);
	}
}
