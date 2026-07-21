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

import com.consumoweb.serprolec.model.dto.request.CategoriaRequestDto;
import com.consumoweb.serprolec.service.ICategoriaService;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

	@Autowired
	private ICategoriaService servicioCategoria;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("categorias", servicioCategoria.listarCategoria());
		return "categoria/listarcategoria";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idCategoria", null);
		model.addAttribute("categoria", new CategoriaRequestDto());
		return "categoria/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		var categoriaBD = servicioCategoria.buscarCategoriaPorId(id);
		CategoriaRequestDto categoria = new CategoriaRequestDto();
		categoria.setNombreCategoria(categoriaBD.getNombreCategoria());
		categoria.setDescripcion(categoriaBD.getDescripcion());
		categoria.setEstado(categoriaBD.getEstado());
		model.addAttribute("idCategoria", id);
		model.addAttribute("categoria", categoria);
		return "categoria/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idCategoria, @ModelAttribute CategoriaRequestDto categoria) {
		if (idCategoria == null) {
			servicioCategoria.guardarCategoria(categoria);
		} else {
			servicioCategoria.actualizarCategoria(idCategoria, categoria);
		}
		return "redirect:/categoria";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioCategoria.eliminarCategoria(id);
		return "redirect:/categoria";
	}
}
