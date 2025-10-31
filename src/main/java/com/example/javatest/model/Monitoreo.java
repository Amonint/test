package com.example.javatest.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Monitoreo {
    private Long idMonitoreo;
    private Usuario usuario;
    private String tipo;
    private LocalDateTime momento;
    private String ipAcceso;
    private String detalle;
    private String actor;
    private String estadoSesion;

    public Monitoreo() {
    }

    public Monitoreo(Long idMonitoreo, Usuario usuario, String tipo, LocalDateTime momento,
                     String ipAcceso, String detalle, String actor, String estadoSesion) {
        this.idMonitoreo = idMonitoreo;
        this.usuario = usuario;
        this.tipo = tipo;
        this.momento = momento;
        this.ipAcceso = ipAcceso;
        this.detalle = detalle;
        this.actor = actor;
        this.estadoSesion = estadoSesion;
    }

    public Long getIdMonitoreo() {
        return idMonitoreo;
    }

    public void setIdMonitoreo(Long idMonitoreo) {
        this.idMonitoreo = idMonitoreo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        if (usuario != null && usuario.getMonitoreo() != this) {
            usuario.setMonitoreo(this);
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getMomento() {
        return momento;
    }

    public void setMomento(LocalDateTime momento) {
        this.momento = momento;
    }

    public String getIpAcceso() {
        return ipAcceso;
    }

    public void setIpAcceso(String ipAcceso) {
        this.ipAcceso = ipAcceso;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public String getActor() {
        return actor;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public String getEstadoSesion() {
        return estadoSesion;
    }

    public void setEstadoSesion(String estadoSesion) {
        this.estadoSesion = estadoSesion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Monitoreo monitoreo)) {
            return false;
        }
        return Objects.equals(idMonitoreo, monitoreo.idMonitoreo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMonitoreo);
    }

    @Override
    public String toString() {
        return "Monitoreo{" +
            "idMonitoreo=" + idMonitoreo +
            ", usuarioId=" + (usuario != null ? usuario.getIdUsuario() : null) +
            ", tipo='" + tipo + '\'' +
            ", momento=" + momento +
            ", ipAcceso='" + ipAcceso + '\'' +
            ", actor='" + actor + '\'' +
            ", estadoSesion='" + estadoSesion + '\'' +
            '}';
    }
}
