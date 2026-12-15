package com.fandevv.biblioteca.dto;

import com.fandevv.biblioteca.enums.StatusEmprestimo;
import com.fandevv.biblioteca.projections.UsuarioEmprestimoProjection;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class UsuarioEmprestimoDTO {

    private String nomeUsuario;
    private String tituloLivro;
    private LocalDateTime dataEmprestimo;
    private LocalDateTime dataPrevistaDevolucao;
    private LocalDateTime dataDevolucao;
    private StatusEmprestimo statusEmprestimo;

    public UsuarioEmprestimoDTO() {

    }

    public UsuarioEmprestimoDTO(String nomeUsuario, String tituloLivro, LocalDateTime dataEmprestimo, LocalDateTime dataPrevistaDevolucao, LocalDateTime dataDevolucao, StatusEmprestimo statusEmprestimo) {
        this.nomeUsuario = nomeUsuario;
        this.tituloLivro = tituloLivro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.dataDevolucao = dataDevolucao;
        this.statusEmprestimo = statusEmprestimo;
    }

    public UsuarioEmprestimoDTO(UsuarioEmprestimoProjection projection) {

        nomeUsuario = projection.getNomeUsuario();
        tituloLivro = projection.getTituloLivro();
        dataEmprestimo = projection.getDataEmprestimo();
        dataPrevistaDevolucao = projection.getDataPrevistaDevolucao();
        dataDevolucao = projection.getDataDevolucao();
        statusEmprestimo = StatusEmprestimo.fromCodigo(projection.getStatusEmprestimo()) ;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public LocalDateTime getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDateTime getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDateTime getDataDevolucao() {
        return dataDevolucao;
    }

    public StatusEmprestimo getStatusEmprestimo() {
        return statusEmprestimo;
    }
}
