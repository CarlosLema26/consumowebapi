package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.RolRequestDto;
import com.consumoweb.serprolec.model.dto.response.RolResponseDto;

public interface IRolService {

	List<RolResponseDto> listarRol();

	RolResponseDto buscarRolPorId(Long id);

	RolResponseDto guardarRol(RolRequestDto rol);

	RolResponseDto actualizarRol(Long id, RolRequestDto rol);

	void eliminarRol(Long id);

}
