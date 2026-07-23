package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.ProductoRequestDto;
import com.consumoweb.serprolec.model.dto.response.ProductoResponseDto;

public interface IProductoService {

	List<ProductoResponseDto> listarProducto();

	ProductoResponseDto buscarProductoPorId(Long id);

	ProductoResponseDto guardarProducto(ProductoRequestDto producto);

	ProductoResponseDto actualizarProducto(Long id, ProductoRequestDto producto);

	void eliminarProducto(Long id);

	void desactivarProducto(Long id);

	List<ProductoResponseDto> buscarProductoPorNombre(String nombreProducto);

	List<ProductoResponseDto> listarProductoStockMinimo();

	List<ProductoResponseDto> buscarProductoPorCategoria(Long idCategoria);

}
