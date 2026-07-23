package com.consumoweb.serprolec.service;

import com.consumoweb.serprolec.model.dto.request.LoginRequestDto;
import com.consumoweb.serprolec.model.dto.response.LoginResponseDto;

public interface IAuthService {

	LoginResponseDto login(LoginRequestDto credenciales);

}
