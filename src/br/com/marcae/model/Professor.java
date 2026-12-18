package br.com.marcae.model;

import java.math.BigDecimal;

public class Professor {

    private Long id;
    private String nome;
    private String contato;
    private String chavePix;
    private BigDecimal valorHora;

    public Professor(Long id, String nome, String contato, String chavePix, BigDecimal valorHora) {
        this.id = id;
        atualizarNome(nome);
        atualizarContato(contato);
        atualizarContato(chavePix);
        atualizarChavePix(chavePix);
        atualizarValorHoraAula(valorHora);
    }

    public long getId() {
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
}
