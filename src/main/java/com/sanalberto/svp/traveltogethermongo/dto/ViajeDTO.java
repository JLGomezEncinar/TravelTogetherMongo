package com.sanalberto.svp.traveltogethermongo.dto;

import java.time.LocalDateTime;



public class ViajeDTO {
    private String nombre;
    private String descripcion;
    private int maxParticipantes;

    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Boolean tabaco;
    private String mascota;

    // Constructor, Getters y Setters


    public ViajeDTO(String nombre, String descripcion, int maxParticipantes, LocalDateTime fechaInicio, LocalDateTime fechaFin, Boolean tabaco, String mascota) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.maxParticipantes = maxParticipantes;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.tabaco = tabaco;
        this.mascota = mascota;
    }


    public ViajeDTO() {
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public int getMaxParticipantes() {
        return maxParticipantes;
    }

    public void setMaxParticipantes(int maxParticipantes) {
        this.maxParticipantes = maxParticipantes;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Boolean getTabaco() {
        return tabaco;
    }

    public void setTabaco(Boolean tabaco) {
        this.tabaco = tabaco;
    }

    public String getMascota() {
        return mascota;
    }

    public void setMascota(String mascota) {
        this.mascota = mascota;
    }

}
