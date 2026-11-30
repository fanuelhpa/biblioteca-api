package com.fandevv.biblioteca.dto;

import com.fandevv.biblioteca.entities.Categoria;

public class CategoriaDTO {

    private Long id;
    private String nome;
    private String descricao;

    public CategoriaDTO() {

    }

    public CategoriaDTO(Long id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    public CategoriaDTO(Categoria entity) {
        id = entity.getId();
        nome = entity.getNome();
        descricao = entity.getDescricao();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }
}
