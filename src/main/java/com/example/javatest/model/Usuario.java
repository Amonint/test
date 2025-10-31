package com.example.javatest.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Usuario {
    private Long idUsuario;
    private Cliente cliente;
    private String usuario;
    private String contrasena;
    private String estadoCuenta;
    private LocalDateTime fechaCreacion;
    private Recuperacion recuperacion;
    private Autenticacion autenticacion;
    private Monitoreo monitoreo;

    public Usuario() {
    }

    public Usuario(Long idUsuario, Cliente cliente, String usuario, String contrasena,
                   String estadoCuenta, LocalDateTime fechaCreacion) {
        this.idUsuario = idUsuario;
        this.cliente = cliente;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.estadoCuenta = estadoCuenta;
        this.fechaCreacion = fechaCreacion;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getEstadoCuenta() {
        return estadoCuenta;
    }

    public void setEstadoCuenta(String estadoCuenta) {
        this.estadoCuenta = estadoCuenta;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Recuperacion getRecuperacion() {
        return recuperacion;
    }

    public void setRecuperacion(Recuperacion recuperacion) {
        this.recuperacion = recuperacion;
    }

    public Autenticacion getAutenticacion() {
        return autenticacion;
    }

    public void setAutenticacion(Autenticacion autenticacion) {
        this.autenticacion = autenticacion;
    }

    public Monitoreo getMonitoreo() {
        return monitoreo;
    }

    public void setMonitoreo(Monitoreo monitoreo) {
        this.monitoreo = monitoreo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Usuario usuario1)) {
            return false;
        }
        return Objects.equals(idUsuario, usuario1.idUsuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario);
    }

    @Override
    public String toString() {
        return "Usuario{" +
            "idUsuario=" + idUsuario +
            ", usuario='" + usuario + '\'' +
            ", estadoCuenta='" + estadoCuenta + '\'' +
            ", fechaCreacion=" + fechaCreacion +
            '}';
    }
}
