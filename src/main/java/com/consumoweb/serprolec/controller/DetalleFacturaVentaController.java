package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.DetalleFacturaVentaDto;
import com.consumoweb.serprolec.dto.FacturaVentaDto;
import com.consumoweb.serprolec.dto.ProductoDto;
import com.consumoweb.serprolec.service.DetalleFacturaVentaService;
import com.consumoweb.serprolec.service.FacturaVentaService;
import com.consumoweb.serprolec.service.ProductoService;

@Controller
@RequestMapping("/detallefacturaventa")
public class DetalleFacturaVentaController {

	private final DetalleFacturaVentaService detalleFacturaVentaService;
	private final ProductoService productoService;
	private final FacturaVentaService facturaVentaService;

	public DetalleFacturaVentaController(DetalleFacturaVentaService detalleFacturaVentaService,
			ProductoService productoService, FacturaVentaService facturaVentaService) {
		this.detalleFacturaVentaService = detalleFacturaVentaService;
		this.productoService = productoService;
		this.facturaVentaService = facturaVentaService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("detalles", detalleFacturaVentaService.listarTodos());
		return "detallefacturaventa/listardetallefacturaventa";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("detalle", new DetalleFacturaVentaDto());
		cargarListas(model);
		return "detallefacturaventa/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		DetalleFacturaVentaDto detalle = detalleFacturaVentaService.buscarPorId(id);
		if (detalle.getFkProductoEntity() == null) {
			detalle.setFkProductoEntity(new ProductoDto());
		}
		if (detalle.getFkFacturaVentaEntity() == null) {
			detalle.setFkFacturaVentaEntity(new FacturaVentaDto());
		}
		model.addAttribute("detalle", detalle);
		cargarListas(model);
		return "detallefacturaventa/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute DetalleFacturaVentaDto detalle) {
		if (detalle.getIdDetalleFacturaVenta() == null) {
			detalleFacturaVentaService.guardar(detalle);
		} else {
			detalleFacturaVentaService.actualizar(detalle.getIdDetalleFacturaVenta(), detalle);
		}
		return "redirect:/detallefacturaventa";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		detalleFacturaVentaService.eliminar(id);
		return "redirect:/detallefacturaventa";
	}

	private void cargarListas(Model model) {
		model.addAttribute("productos", productoService.listarTodos());
		model.addAttribute("facturasVenta", facturaVentaService.listarTodos());
	}
}
