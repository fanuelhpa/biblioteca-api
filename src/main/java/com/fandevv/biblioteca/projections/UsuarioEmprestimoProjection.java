package com.fandevv.biblioteca.projections;

import com.fandevv.biblioteca.enums.StatusEmprestimo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface UsuarioEmprestimoProjection {

    String getNomeUsuario();
    String getTituloLivro();
    LocalDateTime getDataEmprestimo();
    LocalDateTime getDataPrevistaDevolucao();
    LocalDateTime getDataDevolucao();
    Integer getStatusEmprestimo();
}
