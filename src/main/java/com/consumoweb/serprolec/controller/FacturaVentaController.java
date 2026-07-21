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

import com.consumoweb.serprolec.model.dto.request.FacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;
import com.consumoweb.serprolec.service.IClienteService;
import com.consumoweb.serprolec.service.IFacturaVentaService;
import com.consumoweb.serprolec.service.IUsuarioService;

@Controller
@RequestMapping("/facturaventa")
public class FacturaVentaController {

	@Autowired
	private IFacturaVentaService servicioFacturaVenta;

	@Autowired
	private IClienteService servicioCliente;

	@Autowired
	private IUsuarioService servicioUsuario;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("facturasVenta", servicioFacturaVenta.listarFacturaVenta());
		return "facturaventa/listarfacturaventa";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idFacturaVenta", null);
		model.addAttribute("facturaVenta", new FacturaVentaRequestDto());
		cargarListas(model);
		return "facturaventa/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		FacturaVentaResponseDto facturaBD = servicioFacturaVenta.buscarFacturaVentaPorId(id);
		FacturaVentaRequestDto facturaVenta = new FacturaVentaRequestDto();
		facturaVenta.setNumeroFactura(facturaBD.getNumeroFactura());
		facturaVenta.setFechaFactura(facturaBD.getFechaFactura());
		facturaVenta.setFkClienteEntity(facturaBD.getFkClienteEntity());
		facturaVenta.setFkUsuarioEntity(facturaBD.getFkUsuarioEntity());
		facturaVenta.setSubtotal(facturaBD.getSubtotal());
		facturaVenta.setIva(facturaBD.getIva());
		facturaVenta.setTotal(facturaBD.getTotal());
		facturaVenta.setEstado(facturaBD.getEstado());
		model.addAttribute("idFacturaVenta", id);
		model.addAttribute("facturaVenta", facturaVenta);
		cargarListas(model);
		return "facturaventa/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idFacturaVenta,
			@ModelAttribute FacturaVentaRequestDto facturaVenta) {
		if (idFacturaVenta == null) {
			servicioFacturaVenta.guardarFacturaVenta(facturaVenta);
		} else {
			servicioFacturaVenta.actualizarFacturaVenta(idFacturaVenta, facturaVenta);
		}
		return "redirect:/facturaventa";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioFacturaVenta.eliminarFacturaVenta(id);
		return "redirect:/facturaventa";
	}

	private void cargarListas(Model model) {
		model.addAttribute("clientes", servicioCliente.listarCliente());
		model.addAttribute("usuarios", servicioUsuario.listarUsuario());
	}
}
