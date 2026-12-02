package br.edu.utfpr.matriculas.dto;

// Representa os dados JSON trafegados pelo RabbitMQ.
public class ResultadoMatriculaDTO {
    private String ra;
    private String nome;
    private String curso;
    private String status;

    public ResultadoMatriculaDTO() {}

    public ResultadoMatriculaDTO(String ra, String nome, String curso, String status) {
        this.ra = ra;
        this.nome = nome;
        this.curso = curso;
        this.status = status;
    }

    public String getRa() { return ra; }
    public void setRa(String ra) { this.ra = ra; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
