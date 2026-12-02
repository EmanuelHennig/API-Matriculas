package br.edu.utfpr.matriculas.dto;

// Representa os dados JSON trafegados pelo RabbitMQ.
public class SolicitacaoMatriculaDTO {
    private String ra;
    private String nome;
    private String curso;

    public SolicitacaoMatriculaDTO() {}

    public SolicitacaoMatriculaDTO(String ra, String nome, String curso) {
        this.ra = ra;
        this.nome = nome;
        this.curso = curso;
    }

    public String getRa() { return ra; }
    public void setRa(String ra) { this.ra = ra; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
}
