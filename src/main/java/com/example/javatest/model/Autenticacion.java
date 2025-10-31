package com.example.javatest.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Autenticacion {
    private Long idAutenticacion;
    private Usuario usuario;
    private LocalDateTime ultimoAcceso;
    private String numeroSesion;
    private String codigo;
    private String tipoAuth;
    private String claveUSB;
    private String preguntasSeguridad;

    public Autenticacion() {
    }

    public Autenticacion(Long idAutenticacion, Usuario usuario, LocalDateTime ultimoAcceso,
                         String numeroSesion, String codigo, String tipoAuth,
                         String claveUSB, String preguntasSeguridad) {
        this.idAutenticacion = idAutenticacion;
        this.usuario = usuario;
        this.ultimoAcceso = ultimoAcceso;
        this.numeroSesion = numeroSesion;
        this.codigo = codigo;
        this.tipoAuth = tipoAuth;
        this.claveUSB = claveUSB;
        this.preguntasSeguridad = preguntasSeguridad;
    }

    public Long getIdAutenticacion() {
        return idAutenticacion;
    }

    public void setIdAutenticacion(Long idAutenticacion) {
        this.idAutenticacion = idAutenticacion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        if (usuario != null && usuario.getAutenticacion() != this) {
            usuario.setAutenticacion(this);
        }
    }

    public LocalDateTime getUltimoAcceso() {
        return ultimoAcceso;
    }

    public void setUltimoAcceso(LocalDateTime ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }

    public String getNumeroSesion() {
        return numeroSesion;
    }

    public void setNumeroSesion(String numeroSesion) {
        this.numeroSesion = numeroSesion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipoAuth() {
        return tipoAuth;
    }

    public void setTipoAuth(String tipoAuth) {
        this.tipoAuth = tipoAuth;
    }

    public String getClaveUSB() {
        return claveUSB;
    }

    public void setClaveUSB(String claveUSB) {
        this.claveUSB = claveUSB;
    }

    public String getPreguntasSeguridad() {
        return preguntasSeguridad;
    }

    public void setPreguntasSeguridad(String preguntasSeguridad) {
        this.preguntasSeguridad = preguntasSeguridad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Autenticacion that)) {
            return false;
        }
        return Objects.equals(idAutenticacion, that.idAutenticacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAutenticacion);
    }

    @Override
    public String toString() {
        return "Autenticacion{" +
            "idAutenticacion=" + idAutenticacion +
            ", usuarioId=" + (usuario != null ? usuario.getIdUsuario() : null) +
            ", ultimoAcceso=" + ultimoAcceso +
            ", numeroSesion='" + numeroSesion + '\'' +
            ", tipoAuth='" + tipoAuth + '\'' +
            '}';
    }
}
