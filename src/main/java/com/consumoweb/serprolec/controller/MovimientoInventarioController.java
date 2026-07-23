package com.consumoweb.serprolec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.consumoweb.serprolec.model.dto.request.MovimientoInventarioRequestDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;
import com.consumoweb.serprolec.service.IMovimientoInventarioService;
import com.consumoweb.serprolec.service.IProductoService;
import com.consumoweb.serprolec.util.ManejadorErrores;

import jakarta.servlet.http.HttpSession;

/**
 * Los movimientos de inventario son un registro historico: se pueden consultar y
 * crear, pero no editar ni eliminar. Una correccion se hace registrando un
 * movimiento de ajuste, no modificando el historico.
 */
@Controller
@RequestMapping("/movimientoinventario")
public class MovimientoInventarioController {

	@Autowired
	private IMovimientoInventarioService servicioMovimientoInventario;

	@Autowired
	private IProductoService servicioProducto;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("movimientos", servicioMovimientoInventario.listarMovimientoInventario());
		return "movimientoinventario/listarmovimientoinventario";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("movimiento", new MovimientoInventarioRequestDto());
		model.addAttribute("productos", servicioProducto.listarProducto());
		return "movimientoinventario/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute MovimientoInventarioRequestDto movimiento, HttpSession sesion,
			Model model) {
		Long idUsuario = (Long) sesion.getAttribute("idUsuario");
		if (idUsuario != null) {
			UsuarioResponseDto usuario = new UsuarioResponseDto();
			usuario.setIdUsuario(idUsuario);
			movimiento.setFkUsuarioEntity(usuario);
		}

		try {
			servicioMovimientoInventario.guardarMovimientoInventario(movimiento);
			return "redirect:/movimientoinventario";
		} catch (WebClientResponseException ex) {
			// Por ejemplo: stock insuficiente para una salida.
			model.addAttribute("error", ManejadorErrores.extraerMensaje(ex));
			model.addAttribute("movimiento", movimiento);
			model.addAttribute("productos", servicioProducto.listarProducto());
			return "movimientoinventario/formulario";
		}
	}
}
