package com.consumoweb.serprolec.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

import com.consumoweb.serprolec.config.ConfiguracionFacturacion;
import com.consumoweb.serprolec.model.dto.request.CompraRegistroDto;
import com.consumoweb.serprolec.model.dto.request.FacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.FacturaCompraResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaCompraService;
import com.consumoweb.serprolec.service.IFacturaCompraService;
import com.consumoweb.serprolec.service.IProductoService;
import com.consumoweb.serprolec.service.IProveedorService;
import com.consumoweb.serprolec.service.IRegistroCompraService;
import com.consumoweb.serprolec.service.IUsuarioService;
import com.consumoweb.serprolec.util.ManejadorErrores;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/facturacompra")
public class FacturaCompraController {

	@Autowired
	private IFacturaCompraService servicioFacturaCompra;

	@Autowired
	private IProveedorService servicioProveedor;

	@Autowired
	private IUsuarioService servicioUsuario;

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private IRegistroCompraService servicioRegistroCompra;

	@Autowired
	private ConfiguracionFacturacion configuracionFacturacion;

	@Autowired
	private IDetalleFacturaCompraService servicioDetalleFacturaCompra;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("facturasCompra", servicioFacturaCompra.listarFacturaCompra());
		return "facturacompra/listarfacturacompra";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("proveedores", servicioProveedor.listarProveedor());
		model.addAttribute("productos", servicioProducto.listarProducto());
		model.addAttribute("porcentajeIva", configuracionFacturacion.getPorcentajeIva());
		return "facturacompra/registrarcompra";
	}

	/**
	 * Registra la compra completa: primero la cabecera y luego cada detalle.
	 * El backend suma el stock de cada producto al guardar su detalle.
	 */
	@PostMapping("/registrar")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> registrar(@RequestBody CompraRegistroDto compra, HttpSession sesion) {
		Long idUsuario = (Long) sesion.getAttribute("idUsuario");
		if (idUsuario == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(Map.of("ok", false, "mensaje", "La sesion expiro. Vuelva a iniciar sesion."));
		}
		if (compra.getLineas() == null || compra.getLineas().isEmpty()) {
			return ResponseEntity.badRequest()
					.body(Map.of("ok", false, "mensaje", "Debe agregar al menos un producto a la factura."));
		}

		try {
			FacturaCompraResponseDto factura = servicioRegistroCompra.registrarCompra(compra, idUsuario);
			return ResponseEntity.ok(Map.of("ok", true, "idFacturaCompra", factura.getIdFacturaCompra()));
		} catch (WebClientResponseException ex) {
			return ResponseEntity.ok(Map.of("ok", false, "mensaje", ManejadorErrores.extraerMensaje(ex)));
		}
	}

	/** Cabecera de la factura junto con las lineas que le pertenecen. */
	@GetMapping("/detalles/{id}")
	public String verDetalles(@PathVariable Long id, Model model) {
		model.addAttribute("factura", servicioFacturaCompra.buscarFacturaCompraPorId(id));
		model.addAttribute("detalles", servicioDetalleFacturaCompra.listarPorFactura(id));
		return "facturacompra/detallesfactura";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Long id, Model model) {
		FacturaCompraResponseDto facturaBD = servicioFacturaCompra.buscarFacturaCompraPorId(id);
		FacturaCompraRequestDto facturaCompra = new FacturaCompraRequestDto();
		facturaCompra.setNumeroFactura(facturaBD.getNumeroFactura());
		facturaCompra.setFechaFactura(facturaBD.getFechaFactura());
		facturaCompra.setFkProveedorEntity(facturaBD.getFkProveedorEntity());
		facturaCompra.setFkUsuarioEntity(facturaBD.getFkUsuarioEntity());
		facturaCompra.setSubtotal(facturaBD.getSubtotal());
		facturaCompra.setIva(facturaBD.getIva());
		facturaCompra.setTotal(facturaBD.getTotal());
		facturaCompra.setEstado(facturaBD.getEstado());
		model.addAttribute("idFacturaCompra", id);
		model.addAttribute("facturaCompra", facturaCompra);
		cargarListas(model);
		return "facturacompra/formulario";
	}

	@PostMapping("/guardar")
	public String guardar(@RequestParam(required = false) Long idFacturaCompra,
			@ModelAttribute FacturaCompraRequestDto facturaCompra, Model model) {
		try {
			if (idFacturaCompra == null) {
				servicioFacturaCompra.guardarFacturaCompra(facturaCompra);
			} else {
				servicioFacturaCompra.actualizarFacturaCompra(idFacturaCompra, facturaCompra);
			}
			return "redirect:/facturacompra";
		} catch (WebClientResponseException ex) {
			// Por ejemplo: el numero de factura ya existe.
			model.addAttribute("error", ManejadorErrores.extraerMensaje(ex));
			model.addAttribute("idFacturaCompra", idFacturaCompra);
			model.addAttribute("facturaCompra", facturaCompra);
			cargarListas(model);
			return "facturacompra/formulario";
		}
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioFacturaCompra.eliminarFacturaCompra(id);
		return "redirect:/facturacompra";
	}

	/** Anula la factura: el backend revierte el stock y la marca como ANULADA. */
	@GetMapping("/anular/{id}")
	public String anular(@PathVariable Long id, RedirectAttributes atributos) {
		try {
			servicioFacturaCompra.anularFacturaCompra(id);
			atributos.addFlashAttribute("mensaje",
					"Factura anulada. Se revirtio el stock de sus productos.");
		} catch (WebClientResponseException ex) {
			atributos.addFlashAttribute("error", ManejadorErrores.extraerMensaje(ex));
		}
		return "redirect:/facturacompra";
	}

	private void cargarListas(Model model) {
		model.addAttribute("proveedores", servicioProveedor.listarProveedor());
		model.addAttribute("usuarios", servicioUsuario.listarUsuario());
	}
}
