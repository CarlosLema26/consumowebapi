package com.consumoweb.serprolec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.consumoweb.serprolec.model.dto.request.LoginRequestDto;
import com.consumoweb.serprolec.model.dto.response.LoginResponseDto;
import com.consumoweb.serprolec.service.IAuthService;
import com.consumoweb.serprolec.util.ManejadorErrores;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

	@Autowired
	private IAuthService servicioAuth;

	@GetMapping("/login")
	public String mostrarLogin(Model model) {
		model.addAttribute("credenciales", new LoginRequestDto());
		return "login";
	}

	@PostMapping("/login")
	public String login(@ModelAttribute LoginRequestDto credenciales, Model model, HttpSession session) {
		try {
			LoginResponseDto usuario = servicioAuth.login(credenciales);
			session.setAttribute("idUsuario", usuario.getIdUsuario());
			session.setAttribute("nombreUsuario", usuario.getNombreUsuario());
			session.setAttribute("nombreCompleto", usuario.getNombres() + " " + usuario.getApellidos());
			session.setAttribute("rol", usuario.getRol());
			return "redirect:/";
		} catch (WebClientResponseException ex) {
			model.addAttribute("error", ManejadorErrores.extraerMensaje(ex));
			model.addAttribute("credenciales", credenciales);
			return "login";
		}
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
}
