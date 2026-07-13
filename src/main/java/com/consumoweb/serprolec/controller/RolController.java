package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.RolDto;
import com.consumoweb.serprolec.service.RolService;

@Controller
@RequestMapping("/rol")
public class RolController {

	private final RolService rolService;

	public RolController(RolService rolService) {
		this.rolService = rolService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("roles", rolService.listarTodos());
		return "rol/listarrol";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("rol", new RolDto());
		return "rol/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("rol", rolService.buscarPorId(id));
		return "rol/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute RolDto rol) {
		if (rol.getIdRol() == null) {
			rolService.guardar(rol);
		} else {
			rolService.actualizar(rol.getIdRol(), rol);
		}
		return "redirect:/rol";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		rolService.eliminar(id);
		return "redirect:/rol";
	}
}
