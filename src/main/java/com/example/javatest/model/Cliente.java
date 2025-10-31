package com.example.javatest.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cliente {
    private Long idCliente;
    private String nombre;
    private String apellido;
    private String mail;
    private String telefono;
    private final List<Usuario> usuarios = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(Long idCliente, String nombre, String apellido, String mail, String telefono) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.mail = mail;
        this.telefono = telefono;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void addUsuario(Usuario usuario) {
        if (!usuarios.contains(usuario)) {
            usuarios.add(usuario);
            usuario.setCliente(this);
        }
    }

    public void removeUsuario(Usuario usuario) {
        if (usuarios.remove(usuario)) {
            usuario.setCliente(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Cliente cliente)) {
            return false;
        }
        return Objects.equals(idCliente, cliente.idCliente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCliente);
    }

    @Override
    public String toString() {
        return "Cliente{" +
            "idCliente=" + idCliente +
            ", nombre='" + nombre + '\'' +
            ", apellido='" + apellido + '\'' +
            ", mail='" + mail + '\'' +
            ", telefono='" + telefono + '\'' +
            '}';
    }
}
