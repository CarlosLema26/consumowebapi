package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.MovimientoInventarioRequestDto;
import com.consumoweb.serprolec.model.dto.response.MovimientoInventarioResponseDto;

public interface IMovimientoInventarioService {

	List<MovimientoInventarioResponseDto> listarMovimientoInventario();

	MovimientoInventarioResponseDto buscarMovimientoInventarioPorId(Long id);

	MovimientoInventarioResponseDto guardarMovimientoInventario(MovimientoInventarioRequestDto movimiento);

	MovimientoInventarioResponseDto actualizarMovimientoInventario(Long id, MovimientoInventarioRequestDto movimiento);

	void eliminarMovimientoInventario(Long id);

}
