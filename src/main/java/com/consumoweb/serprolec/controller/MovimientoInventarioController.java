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

import com.consumoweb.serprolec.model.dto.request.MovimientoInventarioRequestDto;
import com.consumoweb.serprolec.model.dto.response.MovimientoInventarioResponseDto;
import com.consumoweb.serprolec.service.IMovimientoInventarioService;
import com.consumoweb.serprolec.service.IProductoService;
import com.consumoweb.serprolec.service.IUsuarioService;

@Controller
@RequestMapping("/movimientoinventario")
public class MovimientoInventarioController {

	@Autowired
	private IMovimientoInventarioService servicioMovimientoInventario;

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private IUsuarioService servicioUsuario;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("movimientos", servicioMovimientoInventario.listarMovimientoInventario());
		return "movimientoinventario/listarmovimientoinventario";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idMovimientoInventario", null);
		model.addAttribute("movimiento", new MovimientoInventarioRequestDto());
		cargarListas(model);
		return "movimientoinventario/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		MovimientoInventarioResponseDto movimientoBD = servicioMovimientoInventario.buscarMovimientoInventarioPorId(id);
		MovimientoInventarioRequestDto movimiento = new MovimientoInventarioRequestDto();
		movimiento.setFkProductoEntity(movimientoBD.getFkProductoEntity());
		movimiento.setFkUsuarioEntity(movimientoBD.getFkUsuarioEntity());
		movimiento.setTipoMovimiento(movimientoBD.getTipoMovimiento());
		movimiento.setCantidad(movimientoBD.getCantidad());
		movimiento.setStockAnterior(movimientoBD.getStockAnterior());
		movimiento.setStockNuevo(movimientoBD.getStockNuevo());
		movimiento.setReferencia(movimientoBD.getReferencia());
		movimiento.setObservacion(movimientoBD.getObservacion());
		model.addAttribute("idMovimientoInventario", id);
		model.addAttribute("movimiento", movimiento);
		cargarListas(model);
		return "movimientoinventario/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idMovimientoInventario,
			@ModelAttribute MovimientoInventarioRequestDto movimiento) {
		if (idMovimientoInventario == null) {
			servicioMovimientoInventario.guardarMovimientoInventario(movimiento);
		} else {
			servicioMovimientoInventario.actualizarMovimientoInventario(idMovimientoInventario, movimiento);
		}
		return "redirect:/movimientoinventario";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioMovimientoInventario.eliminarMovimientoInventario(id);
		return "redirect:/movimientoinventario";
	}

	private void cargarListas(Model model) {
		model.addAttribute("productos", servicioProducto.listarProducto());
		model.addAttribute("usuarios", servicioUsuario.listarUsuario());
	}
}
