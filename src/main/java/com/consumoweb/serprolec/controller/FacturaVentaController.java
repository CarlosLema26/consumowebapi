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
import com.consumoweb.serprolec.model.dto.request.FacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.request.VentaRegistroDto;
import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;
import com.consumoweb.serprolec.service.IClienteService;
import com.consumoweb.serprolec.service.IDetalleFacturaVentaService;
import com.consumoweb.serprolec.service.IFacturaVentaService;
import com.consumoweb.serprolec.service.IProductoService;
import com.consumoweb.serprolec.service.IRegistroVentaService;
import com.consumoweb.serprolec.service.IUsuarioService;
import com.consumoweb.serprolec.util.ManejadorErrores;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/facturaventa")
public class FacturaVentaController {

	@Autowired
	private IFacturaVentaService servicioFacturaVenta;

	@Autowired
	private IClienteService servicioCliente;

	@Autowired
	private IUsuarioService servicioUsuario;

	@Autowired
	private IProductoService servicioProducto;

	@Autowired
	private IRegistroVentaService servicioRegistroVenta;

	@Autowired
	private ConfiguracionFacturacion configuracionFacturacion;

	@Autowired
	private IDetalleFacturaVentaService servicioDetalleFacturaVenta;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("facturasVenta", servicioFacturaVenta.listarFacturaVenta());
		return "facturaventa/listarfacturaventa";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("clientes", servicioCliente.listarCliente());
		model.addAttribute("productos", servicioProducto.listarProducto());
		model.addAttribute("porcentajeIva", configuracionFacturacion.getPorcentajeIva());
		return "facturaventa/registrarventa";
	}

	/**
	 * Registra la venta completa: primero la cabecera y luego cada detalle.
	 * El backend valida el stock en cada detalle; si falla se devuelve su mensaje.
	 */
	@PostMapping("/registrar")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> registrar(@RequestBody VentaRegistroDto venta, HttpSession sesion) {
		Long idUsuario = (Long) sesion.getAttribute("idUsuario");
		if (idUsuario == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(Map.of("ok", false, "mensaje", "La sesion expiro. Vuelva a iniciar sesion."));
		}
		if (venta.getLineas() == null || venta.getLineas().isEmpty()) {
			return ResponseEntity.badRequest()
					.body(Map.of("ok", false, "mensaje", "Debe agregar al menos un producto a la factura."));
		}

		try {
			FacturaVentaResponseDto factura = servicioRegistroVenta.registrarVenta(venta, idUsuario);
			return ResponseEntity.ok(Map.of("ok", true, "idFacturaVenta", factura.getIdFacturaVenta()));
		} catch (WebClientResponseException ex) {
			return ResponseEntity.ok(Map.of("ok", false, "mensaje", ManejadorErrores.extraerMensaje(ex)));
		}
	}

	/** Cabecera de la factura junto con las lineas que le pertenecen. */
	@GetMapping("/detalles/{id}")
	public String verDetalles(@PathVariable Long id, Model model) {
		model.addAttribute("factura", servicioFacturaVenta.buscarFacturaVentaPorId(id));
		model.addAttribute("detalles", servicioDetalleFacturaVenta.listarPorFactura(id));
		return "facturaventa/detallesfactura";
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
			@ModelAttribute FacturaVentaRequestDto facturaVenta, Model model) {
		try {
			if (idFacturaVenta == null) {
				servicioFacturaVenta.guardarFacturaVenta(facturaVenta);
			} else {
				servicioFacturaVenta.actualizarFacturaVenta(idFacturaVenta, facturaVenta);
			}
			return "redirect:/facturaventa";
		} catch (WebClientResponseException ex) {
			// Por ejemplo: el numero de factura ya existe.
			model.addAttribute("error", ManejadorErrores.extraerMensaje(ex));
			model.addAttribute("idFacturaVenta", idFacturaVenta);
			model.addAttribute("facturaVenta", facturaVenta);
			cargarListas(model);
			return "facturaventa/formulario";
		}
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioFacturaVenta.eliminarFacturaVenta(id);
		return "redirect:/facturaventa";
	}

	/** Anula la factura: el backend devuelve el stock y la marca como ANULADA. */
	@GetMapping("/anular/{id}")
	public String anular(@PathVariable Long id, RedirectAttributes atributos) {
		try {
			servicioFacturaVenta.anularFacturaVenta(id);
			atributos.addFlashAttribute("mensaje",
					"Factura anulada. Se devolvio el stock de sus productos.");
		} catch (WebClientResponseException ex) {
			atributos.addFlashAttribute("error", ManejadorErrores.extraerMensaje(ex));
		}
		return "redirect:/facturaventa";
	}

	private void cargarListas(Model model) {
		model.addAttribute("clientes", servicioCliente.listarCliente());
		model.addAttribute("usuarios", servicioUsuario.listarUsuario());
	}
}
