package com.fandevv.biblioteca.dto;

import com.fandevv.biblioteca.entities.Emprestimo;
import com.fandevv.biblioteca.enums.StatusEmprestimo;

import java.time.LocalDate;

public class EmprestimoDTO {

    private Long id;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private StatusEmprestimo status;
    private UsuarioMinDTO usuario;
    private LivroMinDTO livro;

    public EmprestimoDTO() {

    }

    public EmprestimoDTO(Long id, LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao, LocalDate dataDevolucao, StatusEmprestimo status, UsuarioMinDTO usuario, LivroMinDTO livro) {
        this.id = id;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.dataDevolucao = dataDevolucao;
        this.status = status;
        this.usuario = usuario;
        this.livro = livro;
    }

    public EmprestimoDTO(Emprestimo entity) {
        id = entity.getId();
        dataEmprestimo = entity.getDataEmprestimo();
        dataPrevistaDevolucao = entity.getDataPrevistaDevolucao();
        dataDevolucao = entity.getDataDevolucao();
        status = entity.getStatus();
        usuario = new UsuarioMinDTO(entity.getUsuario());
        livro = new LivroMinDTO(entity.getLivro());
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public StatusEmprestimo getStatus() {
        return status;
    }

    public UsuarioMinDTO getUsuario() {
        return usuario;
    }

    public LivroMinDTO getLivro() {
        return livro;
    }
}
