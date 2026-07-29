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

import com.consumoweb.serprolec.model.dto.request.AgregarDetalleCompraDto;
import com.consumoweb.serprolec.model.dto.request.DetalleFacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.DetalleFacturaCompraResponseDto;
import com.consumoweb.serprolec.model.dto.response.FacturaCompraResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaCompraService;
import com.consumoweb.serprolec.service.IFacturaCompraService;
import com.consumoweb.serprolec.service.IProductoService;
import com.consumoweb.serprolec.service.IRegistroCompraService;
import com.consumoweb.serprolec.util.ManejadorErrores;

@Controller
@RequestMapping("/detallefacturacompra")
public class DetalleFacturaCompraController {

	@Autowired
	private IDetalleFacturaCompraService servicioDetalleFacturaCompra;

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private IFacturaCompraService servicioFacturaCompra;

	@Autowired
	private IRegistroCompraService servicioRegistroCompra;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("detalles", servicioDetalleFacturaCompra.listarDetalleFacturaCompra());
		return "detallefacturacompra/listardetallefacturacompra";
	}

	@GetMapping("/nuevo")
	public String nuevo(@RequestParam(required = false) Long idFactura, Model model,
			RedirectAttributes atributos) {
		model.addAttribute("productos", servicioProducto.listarProducto());
		if (idFactura != null) {
			// Se llego desde una factura concreta: se muestra como encabezado fijo.
			FacturaCompraResponseDto factura = servicioFacturaCompra.buscarFacturaCompraPorId(idFactura);
			if ("ANULADA".equals(factura.getEstado())) {
				atributos.addFlashAttribute("error", "No se pueden agregar productos a una factura anulada.");
				return "redirect:/facturacompra/detalles/" + idFactura;
			}
			model.addAttribute("facturaSeleccionada", factura);
		} else {
			// Acceso directo: se ofrece el selector de facturas.
			model.addAttribute("facturasCompra", servicioFacturaCompra.listarFacturaCompra());
		}
		return "detallefacturacompra/registrardetalle";
	}

	/**
	 * Agrega uno o varios productos a una factura de compra existente y recalcula
	 * sus totales. El backend suma el stock al guardar cada detalle.
	 */
	@PostMapping("/registrar")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> registrar(@RequestBody AgregarDetalleCompraDto peticion) {
		if (peticion.getIdFacturaCompra() == null) {
			return ResponseEntity.badRequest()
					.body(Map.of("ok", false, "mensaje", "Seleccione la factura de compra."));
		}
		if (peticion.getLineas() == null || peticion.getLineas().isEmpty()) {
			return ResponseEntity.badRequest()
					.body(Map.of("ok", false, "mensaje", "Agregue al menos un producto."));
		}

		try {
			FacturaCompraResponseDto factura = servicioRegistroCompra.agregarDetalles(
					peticion.getIdFacturaCompra(), peticion.getLineas());
			return ResponseEntity.ok(Map.of("ok", true, "idFacturaCompra", factura.getIdFacturaCompra()));
		} catch (WebClientResponseException ex) {
			return ResponseEntity.ok(Map.of("ok", false, "mensaje", ManejadorErrores.extraerMensaje(ex)));
		}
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
