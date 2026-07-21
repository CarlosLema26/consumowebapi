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

import com.consumoweb.serprolec.model.dto.request.UsuarioRequestDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;
import com.consumoweb.serprolec.service.IRolService;
import com.consumoweb.serprolec.service.IUsuarioService;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

	@Autowired
	private IUsuarioService servicioUsuario;

	@Autowired
	private IRolService servicioRol;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("usuarios", servicioUsuario.listarUsuario());
		return "usuario/listarusuario";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idUsuario", null);
		model.addAttribute("usuario", new UsuarioRequestDto());
		model.addAttribute("roles", servicioRol.listarRol());
		return "usuario/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		UsuarioResponseDto usuarioBD = servicioUsuario.buscarUsuarioPorId(id);
		UsuarioRequestDto usuario = new UsuarioRequestDto();
		usuario.setNombres(usuarioBD.getNombres());
		usuario.setApellidos(usuarioBD.getApellidos());
		usuario.setNombreUsuario(usuarioBD.getNombreUsuario());
		usuario.setContrasena(usuarioBD.getContrasena());
		usuario.setCorreo(usuarioBD.getCorreo());
		usuario.setTelefono(usuarioBD.getTelefono());
		usuario.setFkRolEntity(usuarioBD.getFkRolEntity());
		usuario.setEstado(usuarioBD.getEstado());
		model.addAttribute("idUsuario", id);
		model.addAttribute("usuario", usuario);
		model.addAttribute("roles", servicioRol.listarRol());
		return "usuario/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idUsuario, @ModelAttribute UsuarioRequestDto usuario) {
		if (idUsuario == null) {
			servicioUsuario.guardarUsuario(usuario);
		} else {
			servicioUsuario.actualizarUsuario(idUsuario, usuario);
		}
		return "redirect:/usuario";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioUsuario.eliminarUsuario(id);
		return "redirect:/usuario";
	}
}
