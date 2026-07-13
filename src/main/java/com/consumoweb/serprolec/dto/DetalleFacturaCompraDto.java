package com.consumoweb.serprolec.dto;

import java.math.BigDecimal;

public class DetalleFacturaCompraDto {

	private Long idDetalleFacturaCompra;
	private ProductoDto fkProductoEntity = new ProductoDto();
	private FacturaCompraDto fkFacturaCompraEntity = new FacturaCompraDto();
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;

	public Long getIdDetalleFacturaCompra() { return idDetalleFacturaCompra; }
	public void setIdDetalleFacturaCompra(Long idDetalleFacturaCompra) { this.idDetalleFacturaCompra = idDetalleFacturaCompra; }
	public ProductoDto getFkProductoEntity() { return fkProductoEntity; }
	public void setFkProductoEntity(ProductoDto fkProductoEntity) { this.fkProductoEntity = fkProductoEntity; }
	public FacturaCompraDto getFkFacturaCompraEntity() { return fkFacturaCompraEntity; }
	public void setFkFacturaCompraEntity(FacturaCompraDto fkFacturaCompraEntity) { this.fkFacturaCompraEntity = fkFacturaCompraEntity; }
	public Integer getCantidad() { return cantidad; }
	public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
	public BigDecimal getPrecioUnitario() { return precioUnitario; }
	public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
	public BigDecimal getSubtotal() { return subtotal; }
	public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}
