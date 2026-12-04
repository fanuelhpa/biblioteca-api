package com.fandevv.biblioteca.dto;

import com.fandevv.biblioteca.entities.Livro;

public class LivroDTO {

    private Long id;
    private String titulo;
    private String isbn;
    private Integer anoPublicacao;
    private Integer quantidadeTotal;
    private Integer quantidadeDisponivel;
    private AutorDTO autor;
    private CategoriaDTO categoria;

    public LivroDTO() {

    }

    public LivroDTO(Long id, String titulo, String isbn, Integer anoPubicacao, Integer quantidadeTotal, Integer quantidadeDisponivel, AutorDTO autor, CategoriaDTO categoria) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.anoPublicacao = anoPubicacao;
        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.autor = autor;
        this.categoria = categoria;
    }

    public LivroDTO(Livro entity) {
        id = entity.getId();
        titulo = entity.getTitulo();
        isbn = entity.getIsbn();
        anoPublicacao = entity.getAnoPublicacao();
        quantidadeTotal = entity.getQuantidadeTotal();
        quantidadeDisponivel = entity.getQuantidadeDisponivel();
        autor = new AutorDTO(entity.getAutor());
        categoria = new CategoriaDTO(entity.getCategoria());
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public Integer getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public Integer getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public AutorDTO getAutor() {
        return autor;
    }

    public CategoriaDTO getCategoria() {
        return categoria;
    }
}
