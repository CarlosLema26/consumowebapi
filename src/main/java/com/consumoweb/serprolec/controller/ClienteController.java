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

import com.consumoweb.serprolec.model.dto.request.ClienteRequestDto;
import com.consumoweb.serprolec.service.IClienteService;
import com.consumoweb.serprolec.util.ManejadorErrores;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

	@Autowired
	private IClienteService servicioCliente;

	@GetMapping
	public String leerPagina(@RequestParam(required = false) String nombre, Model model) {
		if (nombre != null && !nombre.isBlank()) {
			model.addAttribute("clientes", servicioCliente.buscarClientePorNombres(nombre.trim()));
		} else {
			model.addAttribute("clientes", servicioCliente.listarCliente());
		}
		model.addAttribute("nombre", nombre);
		return "cliente/listarcliente";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idCliente", null);
		model.addAttribute("cliente", new ClienteRequestDto());
		return "cliente/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		var clienteBD = servicioCliente.buscarClientePorId(id);
		ClienteRequestDto cliente = new ClienteRequestDto();
		cliente.setNombres(clienteBD.getNombres());
		cliente.setApellidos(clienteBD.getApellidos());
		cliente.setCedulaRuc(clienteBD.getCedulaRuc());
		cliente.setDireccion(clienteBD.getDireccion());
		cliente.setTelefono(clienteBD.getTelefono());
		cliente.setCorreo(clienteBD.getCorreo());
		cliente.setEstado(clienteBD.getEstado());
		model.addAttribute("idCliente", id);
		model.addAttribute("cliente", cliente);
		return "cliente/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idCliente, @ModelAttribute ClienteRequestDto cliente,
			Model model) {
		try {
			if (idCliente == null) {
				servicioCliente.guardarCliente(cliente);
			} else {
				servicioCliente.actualizarCliente(idCliente, cliente);
			}
			return "redirect:/cliente";
		} catch (WebClientResponseException ex) {
			model.addAttribute("error", ManejadorErrores.extraerMensaje(ex));
			model.addAttribute("idCliente", idCliente);
			model.addAttribute("cliente", cliente);
			return "cliente/formulario";
		}
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioCliente.eliminarCliente(id);
		return "redirect:/cliente";
	}
}
