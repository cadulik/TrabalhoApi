package br.com.suaorg.tarefas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "tarefas")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome da tarefa é obrigatório.")
    @Column(nullable = false)
    private String nome;

    @NotNull(message = "A data de entrega é obrigatória.")
    @FutureOrPresent(message = "A data de entrega não pode estar no passado.")
    @Column(name = "data_entrega", nullable = false)
    private LocalDate dataEntrega;

    @NotBlank(message = "O responsável é obrigatório.")
    @Column(nullable = false)
    private String responsavel;

    // Campos exigidos pelo teste: nome do aluno e RU
    @NotBlank(message = "O nome do aluno é obrigatório.")
    @Column(name = "aluno_nome", nullable = false)
    private String alunoNome;

    @NotBlank(message = "O RU do aluno é obrigatório.")
    @Pattern(regexp = "^[0-9]{4,}$", message = "O RU deve conter pelo menos 4 dígitos numéricos.")
    @Column(name = "aluno_ru", nullable = false)
    private String alunoRu;

    public Tarefa() {}

    public Tarefa(String nome, LocalDate dataEntrega, String responsavel, String alunoNome, String alunoRu) {
        this.nome = nome;
        this.dataEntrega = dataEntrega;
        this.responsavel = responsavel;
        this.alunoNome = alunoNome;
        this.alunoRu = alunoRu;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public LocalDate getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(LocalDate dataEntrega) { this.dataEntrega = dataEntrega; }
    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
    public String getAlunoNome() { return alunoNome; }
    public void setAlunoNome(String alunoNome) { this.alunoNome = alunoNome; }
    public String getAlunoRu() { return alunoRu; }
    public void setAlunoRu(String alunoRu) { this.alunoRu = alunoRu; }
}
