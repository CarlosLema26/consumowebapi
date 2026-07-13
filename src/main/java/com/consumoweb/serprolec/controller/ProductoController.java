package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.CategoriaDto;
import com.consumoweb.serprolec.dto.ProductoDto;
import com.consumoweb.serprolec.service.CategoriaService;
import com.consumoweb.serprolec.service.ProductoService;

@Controller
@RequestMapping("/producto")
public class ProductoController {

	private final ProductoService productoService;
	private final CategoriaService categoriaService;

	public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
		this.productoService = productoService;
		this.categoriaService = categoriaService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("productos", productoService.listarTodos());
		return "producto/listarproducto";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("producto", new ProductoDto());
		model.addAttribute("categorias", categoriaService.listarTodos());
		return "producto/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		ProductoDto producto = productoService.buscarPorId(id);
		if (producto.getFkCategoriaEntity() == null) {
			producto.setFkCategoriaEntity(new CategoriaDto());
		}
		model.addAttribute("producto", producto);
		model.addAttribute("categorias", categoriaService.listarTodos());
		return "producto/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute ProductoDto producto) {
		if (producto.getIdProducto() == null) {
			productoService.guardar(producto);
		} else {
			productoService.actualizar(producto.getIdProducto(), producto);
		}
		return "redirect:/producto";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		productoService.eliminar(id);
		return "redirect:/producto";
	}
}
