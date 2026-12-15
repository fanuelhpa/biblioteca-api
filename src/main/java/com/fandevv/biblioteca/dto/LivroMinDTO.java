package com.fandevv.biblioteca.dto;

import com.fandevv.biblioteca.entities.Livro;

public class LivroMinDTO {

    private Long id;
    private String titulo;

    public LivroMinDTO() {

    }
    public LivroMinDTO(Long id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }
    public LivroMinDTO(Livro entity) {
        id = entity.getId();
        titulo = entity.getTitulo();
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }
}
