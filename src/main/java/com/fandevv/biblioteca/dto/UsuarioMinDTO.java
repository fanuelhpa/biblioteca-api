package com.fandevv.biblioteca.dto;

import com.fandevv.biblioteca.entities.Usuario;

public class UsuarioMinDTO {

    private Long id;
    private String nome;

    public UsuarioMinDTO() {
    }
    public UsuarioMinDTO(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    public UsuarioMinDTO(Usuario entity) {
        id = entity.getId();
        nome = entity.getNome();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
