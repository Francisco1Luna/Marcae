package br.com.marcae.model;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class DisponibilidadeSemanal {

    private Long id;
    private Professor professor;
    private DayOfWeek diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFim;
    private boolean ativo;

    public DisponibilidadeSemanal(Professor professor, DayOfWeek diaSemana, LocalTime horaInicio, LocalTime horaFim) {
        validarProfessor(professor);
        validarDiaSemana(diaSemana);
        validarHorarios(horaInicio,horaFim);
        this.professor = professor;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.ativo = true;
    }

    public Long getId() {
        return id;
    }

    public Professor getProfessor() {
        return professor;
    }

    public DayOfWeek getDiaSemana() {
        return diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFim() {
        return horaFim;
    }

    public boolean isAtivo() {
        return ativo;
    }

    private void validarProfessor(Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("O professor não pode ser nulo.");
        }
    }

    private void validarDiaSemana(DayOfWeek diaSemana) {
        if (diaSemana == null) {
            throw new IllegalArgumentException("O dia não pode ser nulo.");
        }
    }

    private void validarHorarios(LocalTime horaInicio, LocalTime horaFim) {
        if (horaInicio == null || horaFim == null) {
            throw new IllegalArgumentException("O horario de começo/fim não podem ser nulos.");
        }
        if (!horaFim.isAfter(horaInicio)) {
            throw new IllegalArgumentException("A aula não pode iniciar depois do seu final.");
        }
    }

    public boolean sobrepoe(DisponibilidadeSemanal outra) {
        if (outra == null || !this.diaSemana.equals(outra.diaSemana)) {
            return false;
        }
        return this.horaInicio.isBefore(outra.horaFim)
                && this.horaFim.isAfter(outra.horaInicio);
    }

    public boolean comporta(LocalTime inicio, LocalTime fim) {
        if (!this.ativo || inicio == null || fim == null || !fim.isAfter(inicio)) {
            return false;
        }
        return !inicio.isBefore(this.horaInicio)
                && !fim.isAfter(this.horaFim);
    }

    public void ativar() {
        this.ativo = true;
    }

    public void desativar() {
        this.ativo = false;
    }
}
