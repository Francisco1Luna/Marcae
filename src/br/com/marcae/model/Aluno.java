package br.com.marcae.model;

public class Aluno {

    private Long id;
    private String nome;
    private String nomeResponsavel;
    private String contatoResponsavel;
    private String serie;

    public Aluno(String nome, String nomeResponsavel, String contatoResponsavel, String serie) {
        atualizarNome(nome);
        atualizarNomeResponsavel(nomeResponsavel);
        atualizarContatoResponsavel(contatoResponsavel);
        atualizarSerie(serie);
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getNomeResposanvel() {
        return nomeResponsavel;
    }

    public String getContatoResponsavel() {
        return contatoResponsavel;
    }

    public String getSerie() {
        return serie;
    }

    public void atualizarNome(String novoNome) {
        if (novoNome == null || novoNome.isBlank()) {
            throw new IllegalArgumentException("O novo nome não pode ser vazio.");
        }
        this.nome = novoNome.trim();
    }

    public void atualizarNomeResponsavel(String novoNome) {
        if (novoNome == null || novoNome.isBlank()) {
            throw new IllegalArgumentException("O novo nome não deve ser vazio.");
        }
        this.nomeResponsavel = novoNome.trim();
    }

    public void atualizarContatoResponsavel(String novoContato) {
        if (novoContato == null || novoContato.isBlank()) {
            throw new IllegalArgumentException("O novo contato não pode ser vazio.");
        }
        this.contatoResponsavel = novoContato.trim();
    }

    public void atualizarSerie(String novaSerie) {
        if (novaSerie == null || novaSerie.isBlank()) {
            throw new IllegalArgumentException("A nova serie não pode ser vazia.");
        }
        this.serie = novaSerie.trim();
    }
}
