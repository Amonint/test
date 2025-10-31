package com.example.javatest.model;
import java.time.LocalDateTime;
import java.util.Objects;

public class Recuperacion {
    private Long idRecuperacion;
    private Usuario usuario;
    private LocalDateTime fechaExpiracion;
    private String codigoRecuperacion;
    private boolean usado;

    public Recuperacion() {
    }

    public Recuperacion(Long idRecuperacion, Usuario usuario, LocalDateTime fechaExpiracion,
                        String codigoRecuperacion, boolean usado) {
        this.idRecuperacion = idRecuperacion;
        this.usuario = usuario;
        this.fechaExpiracion = fechaExpiracion;
        this.codigoRecuperacion = codigoRecuperacion;
        this.usado = usado;
    }

    public Long getIdRecuperacion() {
        return idRecuperacion;
    }

    public void setIdRecuperacion(Long idRecuperacion) {
        this.idRecuperacion = idRecuperacion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
        if (usuario != null && usuario.getRecuperacion() != this) {
            usuario.setRecuperacion(this);
        }
    }

    public LocalDateTime getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(LocalDateTime fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    public String getCodigoRecuperacion() {
        return codigoRecuperacion;
    }

    public void setCodigoRecuperacion(String codigoRecuperacion) {
        this.codigoRecuperacion = codigoRecuperacion;
    }

    public boolean isUsado() {
        return usado;
    }

    public void setUsado(boolean usado) {
        this.usado = usado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Recuperacion that)) {
            return false;
        }
        return Objects.equals(idRecuperacion, that.idRecuperacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idRecuperacion);
    }

    @Override
    public String toString() {
        return "Recuperacion{" +
            "idRecuperacion=" + idRecuperacion +
            ", usuarioId=" + (usuario != null ? usuario.getIdUsuario() : null) +
            ", fechaExpiracion=" + fechaExpiracion +
            ", codigoRecuperacion='" + codigoRecuperacion + '\'' +
            ", usado=" + usado +
            '}';
    }
}
