package com.consumoweb.serprolec.service;

import java.util.List;

import com.consumoweb.serprolec.model.dto.request.ClienteRequestDto;
import com.consumoweb.serprolec.model.dto.response.ClienteResponseDto;

public interface IClienteService {

	List<ClienteResponseDto> listarCliente();

	ClienteResponseDto buscarClientePorId(Long id);

	List<ClienteResponseDto> buscarClientePorNombres(String nombres);

	ClienteResponseDto guardarCliente(ClienteRequestDto cliente);

	ClienteResponseDto actualizarCliente(Long id, ClienteRequestDto cliente);

	void eliminarCliente(Long id);

}
