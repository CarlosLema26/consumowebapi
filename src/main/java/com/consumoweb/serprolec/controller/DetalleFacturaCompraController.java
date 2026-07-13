package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.DetalleFacturaCompraDto;
import com.consumoweb.serprolec.dto.FacturaCompraDto;
import com.consumoweb.serprolec.dto.ProductoDto;
import com.consumoweb.serprolec.service.DetalleFacturaCompraService;
import com.consumoweb.serprolec.service.FacturaCompraService;
import com.consumoweb.serprolec.service.ProductoService;

@Controller
@RequestMapping("/detallefacturacompra")
public class DetalleFacturaCompraController {

	private final DetalleFacturaCompraService detalleFacturaCompraService;
	private final ProductoService productoService;
	private final FacturaCompraService facturaCompraService;

	public DetalleFacturaCompraController(DetalleFacturaCompraService detalleFacturaCompraService,
			ProductoService productoService, FacturaCompraService facturaCompraService) {
		this.detalleFacturaCompraService = detalleFacturaCompraService;
		this.productoService = productoService;
		this.facturaCompraService = facturaCompraService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("detalles", detalleFacturaCompraService.listarTodos());
		return "detallefacturacompra/listardetallefacturacompra";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("detalle", new DetalleFacturaCompraDto());
		cargarListas(model);
		return "detallefacturacompra/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		DetalleFacturaCompraDto detalle = detalleFacturaCompraService.buscarPorId(id);
		if (detalle.getFkProductoEntity() == null) {
			detalle.setFkProductoEntity(new ProductoDto());
		}
		if (detalle.getFkFacturaCompraEntity() == null) {
			detalle.setFkFacturaCompraEntity(new FacturaCompraDto());
		}
		model.addAttribute("detalle", detalle);
		cargarListas(model);
		return "detallefacturacompra/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute DetalleFacturaCompraDto detalle) {
		if (detalle.getIdDetalleFacturaCompra() == null) {
			detalleFacturaCompraService.guardar(detalle);
		} else {
			detalleFacturaCompraService.actualizar(detalle.getIdDetalleFacturaCompra(), detalle);
		}
		return "redirect:/detallefacturacompra";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		detalleFacturaCompraService.eliminar(id);
		return "redirect:/detallefacturacompra";
	}

	private void cargarListas(Model model) {
		model.addAttribute("productos", productoService.listarTodos());
		model.addAttribute("facturasCompra", facturaCompraService.listarTodos());
	}
}
