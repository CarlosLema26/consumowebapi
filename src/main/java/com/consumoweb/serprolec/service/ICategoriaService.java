package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.CategoriaRequestDto;
import com.consumoweb.serprolec.model.dto.response.CategoriaResponseDto;

public interface ICategoriaService {

	List<CategoriaResponseDto> listarCategoria();

	CategoriaResponseDto buscarCategoriaPorId(Long id);

	CategoriaResponseDto guardarCategoria(CategoriaRequestDto categoria);

	CategoriaResponseDto actualizarCategoria(Long id, CategoriaRequestDto categoria);

	void eliminarCategoria(Long id);

}
