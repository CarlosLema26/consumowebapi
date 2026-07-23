package com.consumoweb.serprolec.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.consumoweb.serprolec.model.dto.request.CompraLineaDto;
import com.consumoweb.serprolec.model.dto.request.CompraRegistroDto;
import com.consumoweb.serprolec.model.dto.request.DetalleFacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.request.FacturaCompraRequestDto;
import com.consumoweb.serprolec.model.dto.response.FacturaCompraResponseDto;
import com.consumoweb.serprolec.model.dto.response.ProductoResponseDto;
import com.consumoweb.serprolec.model.dto.response.ProveedorResponseDto;
import com.consumoweb.serprolec.model.dto.response.UsuarioResponseDto;
import com.consumoweb.serprolec.service.IDetalleFacturaCompraService;
import com.consumoweb.serprolec.service.IFacturaCompraService;
import com.consumoweb.serprolec.service.IRegistroCompraService;

/**
 * Orquesta el registro de una compra completa apoyandose en los servicios ya
 * existentes de factura y detalle, sin conocer los detalles del transporte HTTP.
 */
@Service
public class RegistroCompraServiceImpl implements IRegistroCompraService {

	private final IFacturaCompraService servicioFacturaCompra;
	private final IDetalleFacturaCompraService servicioDetalleFacturaCompra;

	public RegistroCompraServiceImpl(IFacturaCompraService servicioFacturaCompra,
			IDetalleFacturaCompraService servicioDetalleFacturaCompra) {
		this.servicioFacturaCompra = servicioFacturaCompra;
		this.servicioDetalleFacturaCompra = servicioDetalleFacturaCompra;
	}

	@Override
	public FacturaCompraResponseDto registrarCompra(CompraRegistroDto compra, Long idUsuario) {
		FacturaCompraResponseDto facturaCreada = servicioFacturaCompra
				.guardarFacturaCompra(construirCabecera(compra, idUsuario));

		for (CompraLineaDto linea : compra.getLineas()) {
			servicioDetalleFacturaCompra
					.guardarDetalleFacturaCompra(construirDetalle(linea, facturaCreada.getIdFacturaCompra()));
		}

		return facturaCreada;
	}

	@Override
	public FacturaCompraResponseDto agregarDetalles(Long idFacturaCompra, List<CompraLineaDto> lineas) {
		// Guardar cada linea nueva; el backend suma el stock de cada producto.
		// No se actualiza la factura aqui: hacerlo borraria sus detalles por
		// orphanRemoval. El recalculo de totales lo hace el backend.
		for (CompraLineaDto linea : lineas) {
			servicioDetalleFacturaCompra.guardarDetalleFacturaCompra(construirDetalle(linea, idFacturaCompra));
		}
		return servicioFacturaCompra.buscarFacturaCompraPorId(idFacturaCompra);
	}

	private FacturaCompraRequestDto construirCabecera(CompraRegistroDto compra, Long idUsuario) {
		ProveedorResponseDto proveedor = new ProveedorResponseDto();
		proveedor.setIdProveedor(compra.getIdProveedor());

		UsuarioResponseDto usuario = new UsuarioResponseDto();
		usuario.setIdUsuario(idUsuario);

		FacturaCompraRequestDto cabecera = new FacturaCompraRequestDto();
		cabecera.setNumeroFactura(compra.getNumeroFactura());
		cabecera.setFechaFactura(compra.getFechaFactura());
		cabecera.setFkProveedorEntity(proveedor);
		cabecera.setFkUsuarioEntity(usuario);
		cabecera.setSubtotal(compra.getSubtotal());
		cabecera.setIva(compra.getIva());
		cabecera.setTotal(compra.getTotal());
		cabecera.setEstado(compra.getEstado());
		return cabecera;
	}

	private DetalleFacturaCompraRequestDto construirDetalle(CompraLineaDto linea, Long idFacturaCompra) {
		ProductoResponseDto producto = new ProductoResponseDto();
		producto.setIdProducto(linea.getIdProducto());

		FacturaCompraResponseDto factura = new FacturaCompraResponseDto();
		factura.setIdFacturaCompra(idFacturaCompra);

		DetalleFacturaCompraRequestDto detalle = new DetalleFacturaCompraRequestDto();
		detalle.setFkProductoEntity(producto);
		detalle.setFkFacturaCompraEntity(factura);
		detalle.setCantidad(linea.getCantidad());
		detalle.setPrecioUnitario(linea.getPrecioUnitario());
		detalle.setSubtotal(linea.getSubtotal());
		return detalle;
	}
}
