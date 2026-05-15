/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.imposto.sistemasaude;

/**
 *
 * @author jalapc
 */
public class SistemaSaude {

    public static void main(String[] args) {
        Paciente paciente = new Paciente(
                "Maria Silva",
                "123.456.789-00",
                35,
                "(81) 99999-9999"
        );

        Doutor profissional = new Doutor(
                "Dr. João Santos",
                "Clínico Geral",
                "CRM-PE 12345"
        );

        Consulta consulta = new Consulta(
                paciente,
                profissional,
                "20/05/2026",
                "09:30",
                "Agendada"
        );

        Prontuario prontuario = new Prontuario(
                consulta,
                "Paciente relatou dor de cabeça.",
                "Cefaleia leve",
                "Repouso e hidratação"
        );

        System.out.println("=== Sistema de Saúde ===");
        System.out.println("Paciente: " + paciente.getNome());
        System.out.println("Profissional: " + profissional.getNome());
        System.out.println("Especialidade: " + profissional.getEspecialidade());
        System.out.println("Data da consulta: " + consulta.getData());
        System.out.println("Horário: " + consulta.getHorario());
        System.out.println("Status: " + consulta.getStatus());
        System.out.println("Diagnóstico: " + prontuario.getDiagnostico());
        System.out.println("Prescrição: " + prontuario.getPrescricao());
    }
}
