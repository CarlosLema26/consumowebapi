package com.consumoweb.serprolec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.consumoweb.serprolec.model.dto.request.ProveedorRequestDto;
import com.consumoweb.serprolec.service.IProveedorService;
import com.consumoweb.serprolec.util.ManejadorErrores;

@Controller
@RequestMapping("/proveedor")
public class ProveedorController {

	@Autowired
	private IProveedorService servicioProveedor;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("proveedores", servicioProveedor.listarProveedor());
		return "proveedor/listarproveedor";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idProveedor", null);
		model.addAttribute("proveedor", new ProveedorRequestDto());
		return "proveedor/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		var proveedorBD = servicioProveedor.buscarProveedorPorId(id);
		ProveedorRequestDto proveedor = new ProveedorRequestDto();
		proveedor.setNombreProveedor(proveedorBD.getNombreProveedor());
		proveedor.setRuc(proveedorBD.getRuc());
		proveedor.setDireccion(proveedorBD.getDireccion());
		proveedor.setTelefono(proveedorBD.getTelefono());
		proveedor.setCorreo(proveedorBD.getCorreo());
		proveedor.setEstado(proveedorBD.getEstado());
		model.addAttribute("idProveedor", id);
		model.addAttribute("proveedor", proveedor);
		return "proveedor/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idProveedor, @ModelAttribute ProveedorRequestDto proveedor,
			Model model) {
		try {
			if (idProveedor == null) {
				servicioProveedor.guardarProveedor(proveedor);
			} else {
				servicioProveedor.actualizarProveedor(idProveedor, proveedor);
			}
			return "redirect:/proveedor";
		} catch (WebClientResponseException ex) {
			// RUC duplicado, codigo de provincia/establecimiento invalido, etc.
			model.addAttribute("error", ManejadorErrores.extraerMensaje(ex));
			model.addAttribute("idProveedor", idProveedor);
			model.addAttribute("proveedor", proveedor);
			return "proveedor/formulario";
		}
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioProveedor.eliminarProveedor(id);
		return "redirect:/proveedor";
	}
}
