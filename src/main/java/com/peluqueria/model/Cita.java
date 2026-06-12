package com.peluqueria.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Cita {
    private int           id;
    private int           clienteId;
    private int           barberoId;
    private int           servicioId;
    private LocalDateTime fechaHora;
    private String        estado;

    // Campos extra para mostrar nombres en las vistas (joins)
    private String clienteNombre;
    private String barberoNombre;
    private String servicioNombre;

    public Cita() {}

    public Cita(int id, int clienteId, int barberoId, int servicioId,
                LocalDateTime fechaHora, String estado) {
        this.id         = id;
        this.clienteId  = clienteId;
        this.barberoId  = barberoId;
        this.servicioId = servicioId;
        this.fechaHora  = fechaHora;
        this.estado     = estado;
    }

    // Devuelve la fecha formateada para mostrar en JSP
    public String getFechaHoraFormateada() {
        if (fechaHora == null) return "";
        return fechaHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    // Devuelve solo la fecha para el input type="date"
    public String getFechaISO() {
        if (fechaHora == null) return "";
        return fechaHora.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    // Devuelve solo la hora para el input type="time"
    public String getHoraISO() {
        if (fechaHora == null) return "";
        return fechaHora.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    // Getters y setters
    public int           getId()              { return id; }
    public void          setId(int id)        { this.id = id; }

    public int           getClienteId()         { return clienteId; }
    public void          setClienteId(int c)     { this.clienteId = c; }

    public int           getBarberoId()          { return barberoId; }
    public void          setBarberoId(int b)      { this.barberoId = b; }

    public int           getServicioId()          { return servicioId; }
    public void          setServicioId(int s)      { this.servicioId = s; }

    public LocalDateTime getFechaHora()            { return fechaHora; }
    public void          setFechaHora(LocalDateTime f) { this.fechaHora = f; }

    public String        getEstado()               { return estado; }
    public void          setEstado(String e)        { this.estado = e; }

    public String        getClienteNombre()         { return clienteNombre; }
    public void          setClienteNombre(String n) { this.clienteNombre = n; }

    public String        getBarberoNombre()          { return barberoNombre; }
    public void          setBarberoNombre(String n)  { this.barberoNombre = n; }

    public String        getServicioNombre()          { return servicioNombre; }
    public void          setServicioNombre(String n)  { this.servicioNombre = n; }

    @Override
    public String toString() {
        return "Cita{id=" + id + ", fechaHora=" + fechaHora + ", estado='" + estado + "'}";
    }
}