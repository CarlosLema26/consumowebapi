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

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaCompraResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaCompraService;
import com.consumoweb.serprolec.service.IFacturaCompraService;
import com.consumoweb.serprolec.service.IProductoService;

@Controller
@RequestMapping("/detallefacturacompra")
public class DetalleFacturaCompraController {

	@Autowired
	private IDetalleFacturaCompraService servicioDetalleFacturaCompra;

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private IFacturaCompraService servicioFacturaCompra;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("detalles", servicioDetalleFacturaCompra.listarDetalleFacturaCompra());
		return "detallefacturacompra/listardetallefacturacompra";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idDetalleFacturaCompra", null);
		model.addAttribute("detalle", new DetalleFacturaCompraRequestDto());
		cargarListas(model);
		return "detallefacturacompra/formulario";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		DetalleFacturaCompraResponseDto detalleBD = servicioDetalleFacturaCompra.buscarDetalleFacturaCompraPorId(id);
		DetalleFacturaCompraRequestDto detalle = new DetalleFacturaCompraRequestDto();
		detalle.setFkProductoEntity(detalleBD.getFkProductoEntity());
		detalle.setFkFacturaCompraEntity(detalleBD.getFkFacturaCompraEntity());
		detalle.setCantidad(detalleBD.getCantidad());
		detalle.setPrecioUnitario(detalleBD.getPrecioUnitario());
		detalle.setSubtotal(detalleBD.getSubtotal());
		model.addAttribute("idDetalleFacturaCompra", id);
		model.addAttribute("detalle", detalle);
		cargarListas(model);
		return "detallefacturacompra/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idDetalleFacturaCompra,
			@ModelAttribute DetalleFacturaCompraRequestDto detalle) {
		if (idDetalleFacturaCompra == null) {
			servicioDetalleFacturaCompra.guardarDetalleFacturaCompra(detalle);
		} else {
			servicioDetalleFacturaCompra.actualizarDetalleFacturaCompra(idDetalleFacturaCompra, detalle);
		}
		return "redirect:/detallefacturacompra";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioDetalleFacturaCompra.eliminarDetalleFacturaCompra(id);
		return "redirect:/detallefacturacompra";
	}

	private void cargarListas(Model model) {
		model.addAttribute("productos", servicioProducto.listarProducto());
		model.addAttribute("facturasCompra", servicioFacturaCompra.listarFacturaCompra());
	}
}
