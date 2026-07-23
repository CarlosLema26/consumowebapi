package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.consumoweb.serprolec.model.dto.request.DetalleFacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.request.FacturaVentaRequestDto;
import com.consumoweb.serprolec.model.dto.request.VentaLineaDto;
import com.consumoweb.serprolec.model.dto.request.VentaRegistroDto;
import com.consumoweb.serprolec.model.dto.response.ClienteResponseDto;
import com.consumoweb.serprolec.model.dto.response.FacturaVentaResponseDto;
import com.consumoweb.serprolec.model.dto.response.ProductoResponseDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaVentaService;
import com.consumoweb.serprolec.service.IFacturaVentaService;
import com.consumoweb.serprolec.service.IRegistroVentaService;

/**
 * Orquesta el registro de una venta completa apoyandose en los servicios ya
 * existentes de factura y detalle, sin conocer los detalles del transporte HTTP.
 */
@Service
public class RegistroVentaServiceImpl implements IRegistroVentaService {

	private final IFacturaVentaService servicioFacturaVenta;
	private final IDetalleFacturaVentaService servicioDetalleFacturaVenta;

	public RegistroVentaServiceImpl(IFacturaVentaService servicioFacturaVenta,
			IDetalleFacturaVentaService servicioDetalleFacturaVenta) {
		this.servicioFacturaVenta = servicioFacturaVenta;
		this.servicioDetalleFacturaVenta = servicioDetalleFacturaVenta;
	}

	@Override
	public FacturaVentaResponseDto registrarVenta(VentaRegistroDto venta, Long idUsuario) {
		FacturaVentaResponseDto facturaCreada = servicioFacturaVenta
				.guardarFacturaVenta(construirCabecera(venta, idUsuario));

		for (VentaLineaDto linea : venta.getLineas()) {
			servicioDetalleFacturaVenta
					.guardarDetalleFacturaVenta(construirDetalle(linea, facturaCreada.getIdFacturaVenta()));
		}

		return facturaCreada;
	}

	@Override
	public FacturaVentaResponseDto agregarDetalles(Long idFacturaVenta, List<VentaLineaDto> lineas) {
		// Guardar cada linea nueva; el backend valida stock y lo descuenta.
		// No se actualiza la factura aqui: hacerlo borraria sus detalles por
		// orphanRemoval. El recalculo de totales lo hace el backend.
		for (VentaLineaDto linea : lineas) {
			servicioDetalleFacturaVenta.guardarDetalleFacturaVenta(construirDetalle(linea, idFacturaVenta));
		}
		return servicioFacturaVenta.buscarFacturaVentaPorId(idFacturaVenta);
	}

	private FacturaVentaRequestDto construirCabecera(VentaRegistroDto venta, Long idUsuario) {
		ClienteResponseDto cliente = new ClienteResponseDto();
		cliente.setIdCliente(venta.getIdCliente());

		UsuarioResponseDto usuario = new UsuarioResponseDto();
		usuario.setIdUsuario(idUsuario);

		FacturaVentaRequestDto cabecera = new FacturaVentaRequestDto();
		cabecera.setNumeroFactura(venta.getNumeroFactura());
		cabecera.setFechaFactura(venta.getFechaFactura());
		cabecera.setFkClienteEntity(cliente);
		cabecera.setFkUsuarioEntity(usuario);
		cabecera.setSubtotal(venta.getSubtotal());
		cabecera.setIva(venta.getIva());
		cabecera.setTotal(venta.getTotal());
		cabecera.setEstado(venta.getEstado());
		return cabecera;
	}

	private DetalleFacturaVentaRequestDto construirDetalle(VentaLineaDto linea, Long idFacturaVenta) {
		ProductoResponseDto producto = new ProductoResponseDto();
		producto.setIdProducto(linea.getIdProducto());

		FacturaVentaResponseDto factura = new FacturaVentaResponseDto();
		factura.setIdFacturaVenta(idFacturaVenta);

		DetalleFacturaVentaRequestDto detalle = new DetalleFacturaVentaRequestDto();
		detalle.setFkProductoEntity(producto);
		detalle.setFkFacturaVentaEntity(factura);
		detalle.setCantidad(linea.getCantidad());
		detalle.setPrecioUnitario(linea.getPrecioUnitario());
		detalle.setSubtotal(linea.getSubtotal());
		return detalle;
	}
}
