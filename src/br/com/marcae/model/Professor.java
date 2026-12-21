package br.com.marcae.model;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Professor {

    private Long id;
    private String nome;
    private String contato;
    private String chavePix;
    private BigDecimal valorHora;
    private List<DisponibilidadeSemanal> disponibilidades = new ArrayList<>();

    public Professor(String nome, String contato, String chavePix, BigDecimal valorHora) {
        atualizarNome(nome);
        atualizarContato(contato);
        atualizarChavePix(chavePix);
        atualizarValorHoraAula(valorHora);
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getContato() {
        return contato;
    }

    public String getChavePix() {
        return chavePix;
    }

    public BigDecimal getValorHora() {
        return valorHora;
    }

    public List<DisponibilidadeSemanal> getDisponibilidades() {
        return Collections.unmodifiableList(this.disponibilidades);
    }

    public void atualizarNome(String novoNome) {
        if (novoNome == null || novoNome.isBlank()) {
            throw new IllegalArgumentException("O novo nome não pode ser vazio.");
        }
        this.nome = novoNome.trim();
    }

    public void atualizarContato(String novoContato) {
        if (novoContato == null || novoContato.isBlank()) {
            throw new IllegalArgumentException("O novo contato não pode ser vazio.");
        }
        this.contato = novoContato.trim();
    }

    public void atualizarChavePix(String novaChavePix) {
        if (novaChavePix == null || novaChavePix.isBlank()) {
            throw new IllegalArgumentException("A nova chave pix não pode ser vazia.");
        }
        this.chavePix = novaChavePix.trim();
    }

    public void atualizarValorHoraAula(BigDecimal novoValor) {
        if (novoValor == null || novoValor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da hora deve ser maior que zero.");
        }
        this.valorHora = novoValor;
    }

    public void adicionarDisponibilidade(DayOfWeek dia, LocalTime inicio, LocalTime fim) {
        DisponibilidadeSemanal novaDisponibilidade = new DisponibilidadeSemanal(this, dia, inicio, fim);
        for (DisponibilidadeSemanal existente : this.disponibilidades) {
            if (existente.sobrepoe(novaDisponibilidade)) {
                throw new IllegalStateException("Já existe uma disponibilidade nesse horário.");
            }
        }
        disponibilidades.add(novaDisponibilidade);
    }

    public void removerDisponibilidade(DayOfWeek dia, LocalTime inicio, LocalTime fim) {
        boolean removeu = this.disponibilidades.removeIf(existente ->
                existente.getDiaSemana().equals(dia)
                && existente.getHoraInicio().equals(inicio)
                && existente.getHoraFim().equals(fim)
        );

        if (!removeu) {
            throw new IllegalArgumentException("A disponibilidade não existe com esses parâmetros.");
        }
    }
}
