package com.peluqueria.model;

public class Servicio {
    private int    id;
    private String nombre;
    private double precio;
    private int    duracion; // minutos

    public Servicio() {}

    public Servicio(int id, String nombre, double precio, int duracion) {
        this.id       = id;
        this.nombre   = nombre;
        this.precio   = precio;
        this.duracion = duracion;
    }

    public int    getId()              { return id; }
    public void   setId(int id)        { this.id = id; }

    public String getNombre()          { return nombre; }
    public void   setNombre(String n)  { this.nombre = n; }

    public double getPrecio()          { return precio; }
    public void   setPrecio(double p)  { this.precio = p; }

    public int    getDuracion()        { return duracion; }
    public void   setDuracion(int d)   { this.duracion = d; }

    @Override
    public String toString() {
        return "Servicio{id=" + id + ", nombre='" + nombre + "', precio=" + precio + "}";
    }
}