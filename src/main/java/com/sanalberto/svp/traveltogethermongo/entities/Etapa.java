package com.sanalberto.svp.traveltogethermongo.entities;


public class Etapa {

    private String aliasDestino;
    private String nombreDestino;
    private String horaInicio;
    private Integer duracionMinutos;

    public String getIdDestino() {
        return aliasDestino;
    }

    public void setIdDestino(String aliasDestino) {
        this.aliasDestino = aliasDestino;
    }

    public String getNombreDestino() {
        return nombreDestino;
    }

    public void setNombreDestino(String nombreDestino) {
        this.nombreDestino = nombreDestino;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Integer getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(Integer duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }
}
