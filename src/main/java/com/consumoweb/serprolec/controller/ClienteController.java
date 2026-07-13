package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.ClienteDto;
import com.consumoweb.serprolec.service.ClienteService;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

	private final ClienteService clienteService;

	public ClienteController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("clientes", clienteService.listarTodos());
		return "cliente/listarcliente";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("cliente", new ClienteDto());
		return "cliente/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("cliente", clienteService.buscarPorId(id));
		return "cliente/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute ClienteDto cliente) {
		if (cliente.getIdCliente() == null) {
			clienteService.guardar(cliente);
		} else {
			clienteService.actualizar(cliente.getIdCliente(), cliente);
		}
		return "redirect:/cliente";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		clienteService.eliminar(id);
		return "redirect:/cliente";
	}
}
