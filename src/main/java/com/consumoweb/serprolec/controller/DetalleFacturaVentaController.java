package com.consumoweb.serprolec.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.consumoweb.serprolec.model.dto.request.AgregarDetalleVentaDto;
import com.consumoweb.serprolec.model.dto.request.DetalleFacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaVentaResponseDto;
import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaVentaService;
import com.consumoweb.serprolec.service.IFacturaVentaService;
import com.consumoweb.serprolec.service.IProductoService;
import com.consumoweb.serprolec.service.IRegistroVentaService;
import com.consumoweb.serprolec.util.ManejadorErrores;

@Controller
@RequestMapping("/detallefacturaventa")
public class DetalleFacturaVentaController {

	@Autowired
	private IDetalleFacturaVentaService servicioDetalleFacturaVenta;

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private IFacturaVentaService servicioFacturaVenta;

	@Autowired
	private IRegistroVentaService servicioRegistroVenta;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("detalles", servicioDetalleFacturaVenta.listarDetalleFacturaVenta());
		return "detallefacturaventa/listardetallefacturaventa";
	}

	@GetMapping("/nuevo")
	public String nuevo(@RequestParam(required = false) Long idFactura, Model model,
			RedirectAttributes atributos) {
		model.addAttribute("productos", servicioProducto.listarProducto());
		if (idFactura != null) {
			// Se llego desde una factura concreta: se muestra como encabezado fijo.
			FacturaVentaResponseDto factura = servicioFacturaVenta.buscarFacturaVentaPorId(idFactura);
			if ("ANULADA".equals(factura.getEstado())) {
				atributos.addFlashAttribute("error", "No se pueden agregar productos a una factura anulada.");
				return "redirect:/facturaventa/detalles/" + idFactura;
			}
			model.addAttribute("facturaSeleccionada", factura);
		} else {
			// Acceso directo: se ofrece el selector de facturas.
			model.addAttribute("facturasVenta", servicioFacturaVenta.listarFacturaVenta());
		}
		return "detallefacturaventa/registrardetalle";
	}

	/**
	 * Agrega uno o varios productos a una factura de venta existente y recalcula
	 * sus totales. El backend valida el stock al guardar cada detalle.
	 */
	@PostMapping("/registrar")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> registrar(@RequestBody AgregarDetalleVentaDto peticion) {
		if (peticion.getIdFacturaVenta() == null) {
			return ResponseEntity.badRequest()
					.body(Map.of("ok", false, "mensaje", "Seleccione la factura de venta."));
		}
		if (peticion.getLineas() == null || peticion.getLineas().isEmpty()) {
			return ResponseEntity.badRequest()
					.body(Map.of("ok", false, "mensaje", "Agregue al menos un producto."));
		}

		try {
			FacturaVentaResponseDto factura = servicioRegistroVenta.agregarDetalles(
					peticion.getIdFacturaVenta(), peticion.getLineas());
			return ResponseEntity.ok(Map.of("ok", true, "idFacturaVenta", factura.getIdFacturaVenta()));
		} catch (WebClientResponseException ex) {
			return ResponseEntity.ok(Map.of("ok", false, "mensaje", ManejadorErrores.extraerMensaje(ex)));
		}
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
			model.addAttribute("error", ManejadorErrores.extraerMensaje(ex));
			model.addAttribute("idDetalleFacturaVenta", idDetalleFacturaVenta);
			model.addAttribute("detalle", detalle);
			cargarListas(model);
			return "detallefacturaventa/formulario";
		}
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
