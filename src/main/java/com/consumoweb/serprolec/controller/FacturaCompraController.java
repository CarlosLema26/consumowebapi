package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.FacturaCompraDto;
import com.consumoweb.serprolec.dto.ProveedorDto;
import com.consumoweb.serprolec.dto.UsuarioDto;
import com.consumoweb.serprolec.service.FacturaCompraService;
import com.consumoweb.serprolec.service.ProveedorService;
import com.consumoweb.serprolec.service.UsuarioService;

@Controller
@RequestMapping("/facturacompra")
public class FacturaCompraController {

	private final FacturaCompraService facturaCompraService;
	private final ProveedorService proveedorService;
	private final UsuarioService usuarioService;

	public FacturaCompraController(FacturaCompraService facturaCompraService, ProveedorService proveedorService,
			UsuarioService usuarioService) {
		this.facturaCompraService = facturaCompraService;
		this.proveedorService = proveedorService;
		this.usuarioService = usuarioService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("facturasCompra", facturaCompraService.listarTodos());
		return "facturacompra/listarfacturacompra";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("facturaCompra", new FacturaCompraDto());
		cargarListas(model);
		return "facturacompra/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		FacturaCompraDto facturaCompra = facturaCompraService.buscarPorId(id);
		if (facturaCompra.getFkProveedorEntity() == null) {
			facturaCompra.setFkProveedorEntity(new ProveedorDto());
		}
		if (facturaCompra.getFkUsuarioEntity() == null) {
			facturaCompra.setFkUsuarioEntity(new UsuarioDto());
		}
		model.addAttribute("facturaCompra", facturaCompra);
		cargarListas(model);
		return "facturacompra/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute FacturaCompraDto facturaCompra) {
		if (facturaCompra.getIdFacturaCompra() == null) {
			facturaCompraService.guardar(facturaCompra);
		} else {
			facturaCompraService.actualizar(facturaCompra.getIdFacturaCompra(), facturaCompra);
		}
		return "redirect:/facturacompra";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		facturaCompraService.eliminar(id);
		return "redirect:/facturacompra";
	}

	private void cargarListas(Model model) {
		model.addAttribute("proveedores", proveedorService.listarTodos());
		model.addAttribute("usuarios", usuarioService.listarTodos());
	}
}
