package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.ProveedorRequestDto;
import com.consumoweb.serprolec.model.dto.response.ProveedorResponseDto;

public interface IProveedorService {

	List<ProveedorResponseDto> listarProveedor();

	ProveedorResponseDto buscarProveedorPorId(Long id);

	ProveedorResponseDto guardarProveedor(ProveedorRequestDto proveedor);

	ProveedorResponseDto actualizarProveedor(Long id, ProveedorRequestDto proveedor);

	void eliminarProveedor(Long id);

}
