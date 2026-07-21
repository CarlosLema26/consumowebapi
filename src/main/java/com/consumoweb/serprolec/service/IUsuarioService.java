package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.UsuarioRequestDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;

public interface IUsuarioService {

	List<UsuarioResponseDto> listarUsuario();

	UsuarioResponseDto buscarUsuarioPorId(Long id);

	UsuarioResponseDto guardarUsuario(UsuarioRequestDto usuario);

	UsuarioResponseDto actualizarUsuario(Long id, UsuarioRequestDto usuario);

	void eliminarUsuario(Long id);

}
