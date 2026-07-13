package com.consumoweb.serprolec.dto;

import java.math.BigDecimal;

public class DetalleFacturaVentaDto {

	private Long idDetalleFacturaVenta;
	private ProductoDto fkProductoEntity = new ProductoDto();
	private FacturaVentaDto fkFacturaVentaEntity = new FacturaVentaDto();
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotal;

	public Long getIdDetalleFacturaVenta() { return idDetalleFacturaVenta; }
	public void setIdDetalleFacturaVenta(Long idDetalleFacturaVenta) { this.idDetalleFacturaVenta = idDetalleFacturaVenta; }
	public ProductoDto getFkProductoEntity() { return fkProductoEntity; }
	public void setFkProductoEntity(ProductoDto fkProductoEntity) { this.fkProductoEntity = fkProductoEntity; }
	public FacturaVentaDto getFkFacturaVentaEntity() { return fkFacturaVentaEntity; }
	public void setFkFacturaVentaEntity(FacturaVentaDto fkFacturaVentaEntity) { this.fkFacturaVentaEntity = fkFacturaVentaEntity; }
	public Integer getCantidad() { return cantidad; }
	public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
	public BigDecimal getPrecioUnitario() { return precioUnitario; }
	public void setPrecioUnitario(BigDecimal precioUnitario) { this.precioUnitario = precioUnitario; }
	public BigDecimal getSubtotal() { return subtotal; }
	public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}
