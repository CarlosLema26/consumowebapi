package com.consumoweb.serprolec.config;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.consumoweb.serprolec.util.ManejadorErrores;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(WebClientResponseException.class)
	public String manejarErrorApi(WebClientResponseException ex, Model model) {
		model.addAttribute("error", ManejadorErrores.extraerMensaje(ex));
		model.addAttribute("status", ex.getStatusCode().value());
		return "error/general";
	}
}
