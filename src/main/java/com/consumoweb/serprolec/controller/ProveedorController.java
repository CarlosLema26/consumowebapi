package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.ProveedorDto;
import com.consumoweb.serprolec.service.ProveedorService;

@Controller
@RequestMapping("/proveedor")
public class ProveedorController {

	private final ProveedorService proveedorService;

	public ProveedorController(ProveedorService proveedorService) {
		this.proveedorService = proveedorService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("proveedores", proveedorService.listarTodos());
		return "proveedor/listarproveedor";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("proveedor", new ProveedorDto());
		return "proveedor/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("proveedor", proveedorService.buscarPorId(id));
		return "proveedor/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute ProveedorDto proveedor) {
		if (proveedor.getIdProveedor() == null) {
			proveedorService.guardar(proveedor);
		} else {
			proveedorService.actualizar(proveedor.getIdProveedor(), proveedor);
		}
		return "redirect:/proveedor";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		proveedorService.eliminar(id);
		return "redirect:/proveedor";
	}
}
