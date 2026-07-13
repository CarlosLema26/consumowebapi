package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.ClienteDto;
import com.consumoweb.serprolec.dto.FacturaVentaDto;
import com.consumoweb.serprolec.dto.UsuarioDto;
import com.consumoweb.serprolec.service.ClienteService;
import com.consumoweb.serprolec.service.FacturaVentaService;
import com.consumoweb.serprolec.service.UsuarioService;

@Controller
@RequestMapping("/facturaventa")
public class FacturaVentaController {

	private final FacturaVentaService facturaVentaService;
	private final ClienteService clienteService;
	private final UsuarioService usuarioService;

	public FacturaVentaController(FacturaVentaService facturaVentaService, ClienteService clienteService,
			UsuarioService usuarioService) {
		this.facturaVentaService = facturaVentaService;
		this.clienteService = clienteService;
		this.usuarioService = usuarioService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("facturasVenta", facturaVentaService.listarTodos());
		return "facturaventa/listarfacturaventa";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("facturaVenta", new FacturaVentaDto());
		cargarListas(model);
		return "facturaventa/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		FacturaVentaDto facturaVenta = facturaVentaService.buscarPorId(id);
		if (facturaVenta.getFkClienteEntity() == null) {
			facturaVenta.setFkClienteEntity(new ClienteDto());
		}
		if (facturaVenta.getFkUsuarioEntity() == null) {
			facturaVenta.setFkUsuarioEntity(new UsuarioDto());
		}
		model.addAttribute("facturaVenta", facturaVenta);
		cargarListas(model);
		return "facturaventa/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute FacturaVentaDto facturaVenta) {
		if (facturaVenta.getIdFacturaVenta() == null) {
			facturaVentaService.guardar(facturaVenta);
		} else {
			facturaVentaService.actualizar(facturaVenta.getIdFacturaVenta(), facturaVenta);
		}
		return "redirect:/facturaventa";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		facturaVentaService.eliminar(id);
		return "redirect:/facturaventa";
	}

	private void cargarListas(Model model) {
		model.addAttribute("clientes", clienteService.listarTodos());
		model.addAttribute("usuarios", usuarioService.listarTodos());
	}
}
