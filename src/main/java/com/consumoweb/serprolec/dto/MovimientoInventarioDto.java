package com.consumoweb.serprolec.dto;

import java.time.LocalDateTime;

public class MovimientoInventarioDto {

	private Long idMovimientoInventario;
	private ProductoDto fkProductoEntity = new ProductoDto();
	private UsuarioDto fkUsuarioEntity = new UsuarioDto();
	private String tipoMovimiento;
	private Integer cantidad;
	private Integer stockAnterior;
	private Integer stockNuevo;
	private String referencia;
	private String observacion;
	private LocalDateTime fechaMovimiento;

	public Long getIdMovimientoInventario() { return idMovimientoInventario; }
	public void setIdMovimientoInventario(Long idMovimientoInventario) { this.idMovimientoInventario = idMovimientoInventario; }
	public ProductoDto getFkProductoEntity() { return fkProductoEntity; }
	public void setFkProductoEntity(ProductoDto fkProductoEntity) { this.fkProductoEntity = fkProductoEntity; }
	public UsuarioDto getFkUsuarioEntity() { return fkUsuarioEntity; }
	public void setFkUsuarioEntity(UsuarioDto fkUsuarioEntity) { this.fkUsuarioEntity = fkUsuarioEntity; }
	public String getTipoMovimiento() { return tipoMovimiento; }
	public void setTipoMovimiento(String tipoMovimiento) { this.tipoMovimiento = tipoMovimiento; }
	public Integer getCantidad() { return cantidad; }
	public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
	public Integer getStockAnterior() { return stockAnterior; }
	public void setStockAnterior(Integer stockAnterior) { this.stockAnterior = stockAnterior; }
	public Integer getStockNuevo() { return stockNuevo; }
	public void setStockNuevo(Integer stockNuevo) { this.stockNuevo = stockNuevo; }
	public String getReferencia() { return referencia; }
	public void setReferencia(String referencia) { this.referencia = referencia; }
	public String getObservacion() { return observacion; }
	public void setObservacion(String observacion) { this.observacion = observacion; }
	public LocalDateTime getFechaMovimiento() { return fechaMovimiento; }
	public void setFechaMovimiento(LocalDateTime fechaMovimiento) { this.fechaMovimiento = fechaMovimiento; }
}
