package com.consumoweb.serprolec.util;

import java.util.Map;

import org.springframework.web.reactive.function.client.WebClientResponseException;

import tools.jackson.databind.ObjectMapper;

public final class ManejadorErrores {

	private ManejadorErrores() {
	}

	public static String extraerMensaje(WebClientResponseException ex) {
		try {
			Map<?, ?> cuerpo = new ObjectMapper().readValue(ex.getResponseBodyAsString(), Map.class);
			Object mensaje = cuerpo.get("message");
			if (mensaje != null) {
				return mensaje.toString();
			}
		} catch (Exception ignorado) {
			// el cuerpo de la respuesta no es JSON, se usa el texto crudo
		}
		String cuerpoCrudo = ex.getResponseBodyAsString();
		return (cuerpoCrudo == null || cuerpoCrudo.isBlank()) ? ex.getMessage() : cuerpoCrudo;
	}
}
