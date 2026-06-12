package com.peluqueria.model;

public class Barbero {
    private int    id;
    private String nombre;
    private String especialidad;
    private int    usuarioId;

    public Barbero() {}

    public Barbero(int id, String nombre, String especialidad) {
        this.id           = id;
        this.nombre       = nombre;
        this.especialidad = especialidad;
    }

    public int    getId()              { return id; }
    public void   setId(int id)        { this.id = id; }

    public String getNombre()              { return nombre; }
    public void   setNombre(String n)      { this.nombre = n; }

    public String getEspecialidad()        { return especialidad; }
    public void   setEspecialidad(String e){ this.especialidad = e; }

    public int    getUsuarioId()           { return usuarioId; }
    public void   setUsuarioId(int u)      { this.usuarioId = u; }

    @Override
    public String toString() {
        return "Barbero{id=" + id + ", nombre='" + nombre + "'}";
    }
}