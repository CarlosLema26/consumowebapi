package com.consumoweb.serprolec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.consumoweb.serprolec.dto.CategoriaDto;
import com.consumoweb.serprolec.service.CategoriaService;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

	private final CategoriaService categoriaService;

	public CategoriaController(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}

	@GetMapping
	public String listar(Model model) {
		model.addAttribute("categorias", categoriaService.listarTodos());
		return "categoria/listarcategoria";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("categoria", new CategoriaDto());
		return "categoria/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		model.addAttribute("categoria", categoriaService.buscarPorId(id));
		return "categoria/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute CategoriaDto categoria) {
		if (categoria.getIdCategoria() == null) {
			categoriaService.guardar(categoria);
		} else {
			categoriaService.actualizar(categoria.getIdCategoria(), categoria);
		}
		return "redirect:/categoria";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		categoriaService.eliminar(id);
		return "redirect:/categoria";
	}
}
