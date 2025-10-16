package org.serratec.Projeto1.domain;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O titulo não pode ser vazio")
    @Size(max = 40, message = "A quantidade não pode ser maior que 40")
    @Column(length = 40,  nullable = false)
    private String titulo;

    @NotNull(message = "A quantidade não pode ser vazia")
    @Min(value = 1, message = "A quantidade deve ser maior que zero")
    @Column(nullable = false)
    private Long qntPaginas;

    @Valid
    @Embedded
    private Publicacao publicacao;

    public Livro() {}

    public Livro(Long id, String titulo, Long qntPaginas, Publicacao publicacao) {
        this.id = id;
        this.titulo = titulo;
        this.qntPaginas = qntPaginas;
        this.publicacao = publicacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Long getQntPaginas() {
        return qntPaginas;
    }

    public void setQntPaginas(Long qntPaginas) {
        this.qntPaginas = qntPaginas;
    }

    public Publicacao getPublicacao() {
        return publicacao;
    }

    public void setPublicacao(Publicacao publicacao) {
        this.publicacao = publicacao;
    }
}
