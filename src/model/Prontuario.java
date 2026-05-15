/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author jalapc
 */
public class Prontuario {
    private int id;
    private Consulta consulta;
    private String observacao;
    private String diagnostico;
    private String prescricao;

    public Prontuario() {
    }

    public Prontuario(int id, Consulta consulta, String observacao, String diagnostico, String prescricao) {
        this.id = id;
        this.consulta = consulta;
        this.observacao = observacao;
        this.diagnostico = diagnostico;
        this.prescricao = prescricao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getPrescricao() {
        return prescricao;
    }

    public void setPrescricao(String prescricao) {
        this.prescricao = prescricao;
    }

}