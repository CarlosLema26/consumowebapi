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

import com.consumoweb.serprolec.model.dto.request.ProductoRequestDto;
import com.consumoweb.serprolec.model.dto.response.ProductoResponseDto;
import com.consumoweb.serprolec.service.ICategoriaService;
import com.consumoweb.serprolec.service.IProductoService;

@Controller
@RequestMapping("/producto")
public class ProductoController {

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private ICategoriaService servicioCategoria;

	@GetMapping
	public String leerPagina(@RequestParam(required = false) Long idCategoria,
			@RequestParam(required = false) String nombre, Model model) {
		if (nombre != null && !nombre.isBlank()) {
			model.addAttribute("productos", servicioProducto.buscarProductoPorNombre(nombre.trim()));
		} else if (idCategoria == null) {
			model.addAttribute("productos", servicioProducto.listarProducto());
		} else {
			model.addAttribute("productos", servicioProducto.buscarProductoPorCategoria(idCategoria));
		}
		model.addAttribute("idCategoria", idCategoria);
		model.addAttribute("nombre", nombre);
		model.addAttribute("categorias", servicioCategoria.listarCategoria());
		return "producto/listarproducto";
	}

	@GetMapping("/stock-minimo")
	public String stockMinimo(Model model) {
		model.addAttribute("productos", servicioProducto.listarProductoStockMinimo());
		return "producto/listarstockminimo";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idProducto", null);
		model.addAttribute("producto", new ProductoRequestDto());
		model.addAttribute("categorias", servicioCategoria.listarCategoria());
		return "producto/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		ProductoResponseDto productoBD = servicioProducto.buscarProductoPorId(id);
		ProductoRequestDto producto = new ProductoRequestDto();
		producto.setCodigoProducto(productoBD.getCodigoProducto());
		producto.setNombreProducto(productoBD.getNombreProducto());
		producto.setDescripcion(productoBD.getDescripcion());
		producto.setFkCategoriaEntity(productoBD.getFkCategoriaEntity());
		producto.setPrecioCompra(productoBD.getPrecioCompra());
		producto.setPrecioVenta(productoBD.getPrecioVenta());
		producto.setStockActual(productoBD.getStockActual());
		producto.setStockMinimo(productoBD.getStockMinimo());
		producto.setEstado(productoBD.getEstado());
		model.addAttribute("idProducto", id);
		model.addAttribute("producto", producto);
		model.addAttribute("categorias", servicioCategoria.listarCategoria());
		return "producto/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idProducto, @ModelAttribute ProductoRequestDto producto) {
		if (idProducto == null) {
			servicioProducto.guardarProducto(producto);
		} else {
			servicioProducto.actualizarProducto(idProducto, producto);
		}
		return "redirect:/producto";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioProducto.eliminarProducto(id);
		return "redirect:/producto";
	}

	@GetMapping("/desactivar/{id}")
	public String desactivar(@PathVariable Long id) {
		servicioProducto.desactivarProducto(id);
		return "redirect:/producto";
	}
}
