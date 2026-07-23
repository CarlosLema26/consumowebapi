package com.consumoweb.serprolec.config;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


 /*El porcentaje de IVA se define en application.properties
*/
@Component
public class ConfiguracionFacturacion {

	private final BigDecimal porcentajeIva;

	public ConfiguracionFacturacion(@Value("${app.iva.porcentaje:0.15}") BigDecimal porcentajeIva) {
		this.porcentajeIva = porcentajeIva;
	}

	/** Fraccion decimal usada para calcular el IVA, por ejemplo 0.15. */
	public BigDecimal getPorcentajeIva() {
		return porcentajeIva;
	}

	/** El mismo valor expresado en porcentaje para mostrarlo en pantalla, por ejemplo 15. */
	public BigDecimal getPorcentajeIvaComoEntero() {
		return porcentajeIva.multiply(BigDecimal.valueOf(100)).stripTrailingZeros();
	}
}
