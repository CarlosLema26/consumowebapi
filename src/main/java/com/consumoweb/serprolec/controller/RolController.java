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

import com.consumoweb.serprolec.model.dto.request.RolRequestDto;
import com.consumoweb.serprolec.service.IRolService;

@Controller
@RequestMapping("/rol")
public class RolController {

	@Autowired
	private IRolService servicioRol;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("roles", servicioRol.listarRol());
		return "rol/listarrol";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idRol", null);
		model.addAttribute("rol", new RolRequestDto());
		return "rol/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		var rolBD = servicioRol.buscarRolPorId(id);
		RolRequestDto rol = new RolRequestDto();
		rol.setNombreRol(rolBD.getNombreRol());
		rol.setDescripcion(rolBD.getDescripcion());
		model.addAttribute("idRol", id);
		model.addAttribute("rol", rol);
		return "rol/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idRol, @ModelAttribute RolRequestDto rol) {
		if (idRol == null) {
			servicioRol.guardarRol(rol);
		} else {
			servicioRol.actualizarRol(idRol, rol);
		}
		return "redirect:/rol";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioRol.eliminarRol(id);
		return "redirect:/rol";
	}
}
