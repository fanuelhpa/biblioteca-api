package com.fandevv.biblioteca.dto;

import com.fandevv.biblioteca.entities.Livro;

public class LivroDTO {

    private Long id;
    private String titulo;
    private Integer anoPubicacao;
    private AutorDTO autor;
    private CategoriaDTO categoria;

    public LivroDTO() {

    }

    public LivroDTO(Long id, String titulo, Integer anoPubicacao, AutorDTO autor, CategoriaDTO categoria) {
        this.id = id;
        this.titulo = titulo;
        this.anoPubicacao = anoPubicacao;
        this.autor = autor;
        this.categoria = categoria;
    }

    public LivroDTO(Livro entity) {
        id = entity.getId();
        titulo = entity.getTitulo();
        anoPubicacao = entity.getAnoPublicacao();
        autor = new AutorDTO(entity.getAutor());
        categoria = new CategoriaDTO(entity.getCategoria());
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getAnoPubicacao() {
        return anoPubicacao;
    }

    public AutorDTO getAutor() {
        return autor;
    }

    public CategoriaDTO getCategoria() {
        return categoria;
    }
}
