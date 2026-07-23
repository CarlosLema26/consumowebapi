package com.consumoweb.serprolec.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.ProductoRequestDto;
import com.consumoweb.serprolec.model.dto.response.ProductoResponseDto;
import com.consumoweb.serprolec.service.IProductoService;

@Service
public class ProductoServiceImpl implements IProductoService {

	private final WebClient webClient;

	public ProductoServiceImpl(WebClient webClient) {
		this.webClient = webClient;
	}

	@Override
	public List<ProductoResponseDto> listarProducto() {
		return webClient.get().uri("/Producto").retrieve()
				.bodyToFlux(ProductoResponseDto.class).collectList().block();
	}

	@Override
	public ProductoResponseDto buscarProductoPorId(Long id) {
		return webClient.get().uri("/Producto/{id}", id).retrieve()
				.bodyToMono(ProductoResponseDto.class).block();
	}

	@Override
	public ProductoResponseDto guardarProducto(ProductoRequestDto producto) {
		return webClient.post().uri("/Producto").bodyValue(producto).retrieve()
				.bodyToMono(ProductoResponseDto.class).block();
	}

	@Override
	public ProductoResponseDto actualizarProducto(Long id, ProductoRequestDto producto) {
		return webClient.put().uri("/Producto/{id}", id).bodyValue(producto).retrieve()
				.bodyToMono(ProductoResponseDto.class).block();
	}

	@Override
	public void eliminarProducto(Long id) {
		webClient.delete().uri("/Producto/{id}", id).retrieve().toBodilessEntity().block();
	}

	@Override
	public void desactivarProducto(Long id) {
		webClient.patch().uri("/Producto/{id}/desactivar", id).retrieve().toBodilessEntity().block();
	}

	@Override
	public List<ProductoResponseDto> buscarProductoPorNombre(String nombreProducto) {
		return webClient.get().uri("/Producto/buscar/{nombreProducto}", nombreProducto).retrieve()
				.bodyToFlux(ProductoResponseDto.class).collectList().block();
	}

	@Override
	public List<ProductoResponseDto> listarProductoStockMinimo() {
		return webClient.get().uri("/Producto/stock-minimo").retrieve()
				.bodyToFlux(ProductoResponseDto.class).collectList().block();
	}

	@Override
	public List<ProductoResponseDto> buscarProductoPorCategoria(Long idCategoria) {
		return webClient.post().uri("/Producto/buscar/categoria")
				.bodyValue(Map.of("idCategoria", idCategoria)).retrieve()
				.bodyToFlux(ProductoResponseDto.class).collectList().block();
	}

}
