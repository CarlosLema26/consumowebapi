package com.consumoweb.serprolec.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.consumoweb.serprolec.model.dto.request.LoginRequestDto;
import com.consumoweb.serprolec.model.dto.response.LoginResponseDto;
import com.consumoweb.serprolec.service.IAuthService;

@Service
public class AuthServiceImpl implements IAuthService {

	private final WebClient webClient;
	private final String loginUrl;

	public AuthServiceImpl(WebClient webClient, @Value("${api.inventario.host}") String host) {
		this.webClient = webClient;
		this.loginUrl = host + "/api/auth/login";
	}

	@Override
	public LoginResponseDto login(LoginRequestDto credenciales) {
		return webClient.post().uri(loginUrl).bodyValue(credenciales).retrieve()
				.bodyToMono(LoginResponseDto.class).block();
	}

}
