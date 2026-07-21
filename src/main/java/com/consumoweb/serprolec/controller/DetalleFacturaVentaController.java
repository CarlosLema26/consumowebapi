package com.consumoweb.serprolec.controller;

import java.util.Map;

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

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaVentaResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaVentaService;
import com.consumoweb.serprolec.service.IFacturaVentaService;
import com.consumoweb.serprolec.service.IProductoService;
import tools.jackson.databind.ObjectMapper;

@Controller
@RequestMapping("/detallefacturaventa")
public class DetalleFacturaVentaController {

	@Autowired
	private IDetalleFacturaVentaService servicioDetalleFacturaVenta;

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private IFacturaVentaService servicioFacturaVenta;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("detalles", servicioDetalleFacturaVenta.listarDetalleFacturaVenta());
		return "detallefacturaventa/listardetallefacturaventa";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idDetalleFacturaVenta", null);
		model.addAttribute("detalle", new DetalleFacturaVentaRequestDto());
		cargarListas(model);
		return "detallefacturaventa/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		DetalleFacturaVentaResponseDto detalleBD = servicioDetalleFacturaVenta.buscarDetalleFacturaVentaPorId(id);
		DetalleFacturaVentaRequestDto detalle = new DetalleFacturaVentaRequestDto();
		detalle.setFkProductoEntity(detalleBD.getFkProductoEntity());
		detalle.setFkFacturaVentaEntity(detalleBD.getFkFacturaVentaEntity());
		detalle.setCantidad(detalleBD.getCantidad());
		detalle.setPrecioUnitario(detalleBD.getPrecioUnitario());
		detalle.setSubtotal(detalleBD.getSubtotal());
		model.addAttribute("idDetalleFacturaVenta", id);
		model.addAttribute("detalle", detalle);
		cargarListas(model);
		return "detallefacturaventa/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idDetalleFacturaVenta,
			@ModelAttribute DetalleFacturaVentaRequestDto detalle, Model model) {
		try {
			if (idDetalleFacturaVenta == null) {
				servicioDetalleFacturaVenta.guardarDetalleFacturaVenta(detalle);
			} else {
				servicioDetalleFacturaVenta.actualizarDetalleFacturaVenta(idDetalleFacturaVenta, detalle);
			}
			return "redirect:/detallefacturaventa";
		} catch (WebClientResponseException ex) {
			model.addAttribute("error", extraerMensajeError(ex));
			model.addAttribute("idDetalleFacturaVenta", idDetalleFacturaVenta);
			model.addAttribute("detalle", detalle);
			cargarListas(model);
			return "detallefacturaventa/formulario";
		}
	}

	private String extraerMensajeError(WebClientResponseException ex) {
		try {
			Map<?, ?> cuerpo = new ObjectMapper().readValue(ex.getResponseBodyAsString(), Map.class);
			Object mensaje = cuerpo.get("message");
			if (mensaje != null) {
				return mensaje.toString();
			}
		} catch (Exception ignorado) {
			// el cuerpo de la respuesta no es JSON, se usa el texto crudo
		}
		return ex.getResponseBodyAsString();
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioDetalleFacturaVenta.eliminarDetalleFacturaVenta(id);
		return "redirect:/detallefacturaventa";
	}

	private void cargarListas(Model model) {
		model.addAttribute("productos", servicioProducto.listarProducto());
		model.addAttribute("facturasVenta", servicioFacturaVenta.listarFacturaVenta());
	}
}
