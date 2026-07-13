package com.consumoweb.serprolec.dto;

import java.time.LocalDateTime;

public class UsuarioDto {

	private Long idUsuario;
	private String nombres;
	private String apellidos;
	private String nombreUsuario;
	private String contrasena;
	private String correo;
	private String telefono;
	private RolDto fkRolEntity = new RolDto();
	private String estado;
	private LocalDateTime fechaCreacion;

	public Long getIdUsuario() { return idUsuario; }
	public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
	public String getNombres() { return nombres; }
	public void setNombres(String nombres) { this.nombres = nombres; }
	public String getApellidos() { return apellidos; }
	public void setApellidos(String apellidos) { this.apellidos = apellidos; }
	public String getNombreUsuario() { return nombreUsuario; }
	public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
	public String getContrasena() { return contrasena; }
	public void setContrasena(String contrasena) { this.contrasena = contrasena; }
	public String getCorreo() { return correo; }
	public void setCorreo(String correo) { this.correo = correo; }
	public String getTelefono() { return telefono; }
	public void setTelefono(String telefono) { this.telefono = telefono; }
	public RolDto getFkRolEntity() { return fkRolEntity; }
	public void setFkRolEntity(RolDto fkRolEntity) { this.fkRolEntity = fkRolEntity; }
	public String getEstado() { return estado; }
	public void setEstado(String estado) { this.estado = estado; }
	public LocalDateTime getFechaCreacion() { return fechaCreacion; }
	public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}
