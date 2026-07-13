package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.RolDto;
import com.consumoweb.serprolec.dto.UsuarioDto;
import com.consumoweb.serprolec.service.RolService;
import com.consumoweb.serprolec.service.UsuarioService;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

	private final UsuarioService usuarioService;
	private final RolService rolService;

	public UsuarioController(UsuarioService usuarioService, RolService rolService) {
		this.usuarioService = usuarioService;
		this.rolService = rolService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("usuarios", usuarioService.listarTodos());
		return "usuario/listarusuario";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("usuario", new UsuarioDto());
		model.addAttribute("roles", rolService.listarTodos());
		return "usuario/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		UsuarioDto usuario = usuarioService.buscarPorId(id);
		if (usuario.getFkRolEntity() == null) {
			usuario.setFkRolEntity(new RolDto());
		}
		model.addAttribute("usuario", usuario);
		model.addAttribute("roles", rolService.listarTodos());
		return "usuario/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute UsuarioDto usuario) {
		if (usuario.getIdUsuario() == null) {
			usuarioService.guardar(usuario);
		} else {
			usuarioService.actualizar(usuario.getIdUsuario(), usuario);
		}
		return "redirect:/usuario";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		usuarioService.eliminar(id);
		return "redirect:/usuario";
	}
}
