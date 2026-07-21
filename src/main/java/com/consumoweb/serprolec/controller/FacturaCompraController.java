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

import com.consumoweb.serprolec.model.dto.request.FacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.FacturaCompraResponseDto;
import com.consumoweb.serprolec.service.IFacturaCompraService;
import com.consumoweb.serprolec.service.IProveedorService;
import com.consumoweb.serprolec.service.IUsuarioService;

@Controller
@RequestMapping("/facturacompra")
public class FacturaCompraController {

	@Autowired
	private IFacturaCompraService servicioFacturaCompra;

	@Autowired
	private IProveedorService servicioProveedor;

	@Autowired
	private IUsuarioService servicioUsuario;

	@GetMapping
	public String leerPagina(Model model) {
		model.addAttribute("facturasCompra", servicioFacturaCompra.listarFacturaCompra());
		return "facturacompra/listarfacturacompra";
	}

	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		model.addAttribute("idFacturaCompra", null);
		model.addAttribute("facturaCompra", new FacturaCompraRequestDto());
		cargarListas(model);
		return "facturacompra/formulario";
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
			@ModelAttribute FacturaCompraRequestDto facturaCompra) {
		if (idFacturaCompra == null) {
			servicioFacturaCompra.guardarFacturaCompra(facturaCompra);
		} else {
			servicioFacturaCompra.actualizarFacturaCompra(idFacturaCompra, facturaCompra);
		}
		return "redirect:/facturacompra";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) {
		servicioFacturaCompra.eliminarFacturaCompra(id);
		return "redirect:/facturacompra";
	}

	private void cargarListas(Model model) {
		model.addAttribute("proveedores", servicioProveedor.listarProveedor());
		model.addAttribute("usuarios", servicioUsuario.listarUsuario());
	}
}
