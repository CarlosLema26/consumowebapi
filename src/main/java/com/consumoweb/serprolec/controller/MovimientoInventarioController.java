package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.MovimientoInventarioDto;
import com.consumoweb.serprolec.dto.ProductoDto;
import com.consumoweb.serprolec.dto.UsuarioDto;
import com.consumoweb.serprolec.service.MovimientoInventarioService;
import com.consumoweb.serprolec.service.ProductoService;
import com.consumoweb.serprolec.service.UsuarioService;

@Controller
@RequestMapping("/movimientoinventario")
public class MovimientoInventarioController {

	private final MovimientoInventarioService movimientoInventarioService;
	private final ProductoService productoService;
	private final UsuarioService usuarioService;

	public MovimientoInventarioController(MovimientoInventarioService movimientoInventarioService,
			ProductoService productoService, UsuarioService usuarioService) {
		this.movimientoInventarioService = movimientoInventarioService;
		this.productoService = productoService;
		this.usuarioService = usuarioService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("movimientos", movimientoInventarioService.listarTodos());
		return "movimientoinventario/listarmovimientoinventario";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("movimiento", new MovimientoInventarioDto());
		cargarListas(model);
		return "movimientoinventario/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		MovimientoInventarioDto movimiento = movimientoInventarioService.buscarPorId(id);
		if (movimiento.getFkProductoEntity() == null) {
			movimiento.setFkProductoEntity(new ProductoDto());
		}
		if (movimiento.getFkUsuarioEntity() == null) {
			movimiento.setFkUsuarioEntity(new UsuarioDto());
		}
		model.addAttribute("movimiento", movimiento);
		cargarListas(model);
		return "movimientoinventario/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute MovimientoInventarioDto movimiento) {
		if (movimiento.getIdMovimientoInventario() == null) {
			movimientoInventarioService.guardar(movimiento);
		} else {
			movimientoInventarioService.actualizar(movimiento.getIdMovimientoInventario(), movimiento);
		}
		return "redirect:/movimientoinventario";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		movimientoInventarioService.eliminar(id);
		return "redirect:/movimientoinventario";
	}

	private void cargarListas(Model model) {
		model.addAttribute("productos", productoService.listarTodos());
		model.addAttribute("usuarios", usuarioService.listarTodos());
	}
}
