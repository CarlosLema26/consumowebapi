package com.consumoweb.serprolec.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;
import com.consumoweb.serprolec.service.IFacturaVentaService;
import com.consumoweb.serprolec.service.IProductoService;

@Controller
public class InicioController {

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private IFacturaVentaService servicioFacturaVenta;

	@GetMapping("/")
	public String inicio(Model model) {
		model.addAttribute("productosStockMinimo", servicioProducto.listarProductoStockMinimo());

		List<FacturaVentaResponseDto> ventasPendientes = servicioFacturaVenta.listarFacturaVenta().stream()
				.filter(factura -> "PENDIENTE".equalsIgnoreCase(factura.getEstado()))
				.toList();
		model.addAttribute("ventasPendientes", ventasPendientes);

		return "index";
	}
}
