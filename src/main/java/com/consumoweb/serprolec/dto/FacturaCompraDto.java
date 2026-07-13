package com.consumoweb.serprolec.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FacturaCompraDto {

	private Long idFacturaCompra;
	private String numeroFactura;
	private LocalDate fechaFactura;
	private ProveedorDto fkProveedorEntity = new ProveedorDto();
	private UsuarioDto fkUsuarioEntity = new UsuarioDto();
	private BigDecimal subtotal;
	private BigDecimal iva;
	private BigDecimal total;
	private String estado;
	private LocalDateTime fechaRegistro;

	public Long getIdFacturaCompra() { return idFacturaCompra; }
	public void setIdFacturaCompra(Long idFacturaCompra) { this.idFacturaCompra = idFacturaCompra; }
	public String getNumeroFactura() { return numeroFactura; }
	public void setNumeroFactura(String numeroFactura) { this.numeroFactura = numeroFactura; }
	public LocalDate getFechaFactura() { return fechaFactura; }
	public void setFechaFactura(LocalDate fechaFactura) { this.fechaFactura = fechaFactura; }
	public ProveedorDto getFkProveedorEntity() { return fkProveedorEntity; }
	public void setFkProveedorEntity(ProveedorDto fkProveedorEntity) { this.fkProveedorEntity = fkProveedorEntity; }
	public UsuarioDto getFkUsuarioEntity() { return fkUsuarioEntity; }
	public void setFkUsuarioEntity(UsuarioDto fkUsuarioEntity) { this.fkUsuarioEntity = fkUsuarioEntity; }
	public BigDecimal getSubtotal() { return subtotal; }
	public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
	public BigDecimal getIva() { return iva; }
	public void setIva(BigDecimal iva) { this.iva = iva; }
	public BigDecimal getTotal() { return total; }
	public void setTotal(BigDecimal total) { this.total = total; }
	public String getEstado() { return estado; }
	public void setEstado(String estado) { this.estado = estado; }
	public LocalDateTime getFechaRegistro() { return fechaRegistro; }
	public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
