package com.peluqueria.model;

public class Cliente {
    private int    id;
    private String nombre;
    private String telefono;
    private String email;
    private int    usuarioId;

    public Cliente() {}

    public Cliente(int id, String nombre, String telefono, String email) {
        this.id       = id;
        this.nombre   = nombre;
        this.telefono = telefono;
        this.email    = email;
    }

    // Getters y setters
    public int    getId()        { return id; }
    public void   setId(int id)  { this.id = id; }

    public String getNombre()           { return nombre; }
    public void   setNombre(String n)   { this.nombre = n; }

    public String getTelefono()         { return telefono; }
    public void   setTelefono(String t) { this.telefono = t; }

    public String getEmail()            { return email; }
    public void   setEmail(String e)    { this.email = e; }

    public int    getUsuarioId()        { return usuarioId; }
    public void   setUsuarioId(int u)   { this.usuarioId = u; }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nombre='" + nombre + "'}";
    }
}