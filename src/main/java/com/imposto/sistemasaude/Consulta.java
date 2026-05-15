/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.imposto.sistemasaude;

/**
 *
 * @author jalapc
 */
public class Consulta {
    private Paciente paciente;
    private Doutor doutor;
    private String data;
    private String horario;
    private String status;

    public Consulta() {
    }

    public Consulta(Paciente paciente, Doutor doutor, String data, String horario, String status) {
        this.paciente = paciente;
        this.doutor = doutor;
        this.data = data;
        this.horario = horario;
        this.status = status;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Doutor getDoutor() {
        return doutor;
    }

    public void setDoutor(Doutor doutor) {
        this.doutor = doutor;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }    
}
