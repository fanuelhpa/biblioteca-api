package com.fandevv.biblioteca.services;

import com.fandevv.biblioteca.dto.EmprestimoDTO;
import com.fandevv.biblioteca.entities.Emprestimo;
import com.fandevv.biblioteca.entities.Livro;
import com.fandevv.biblioteca.entities.Multa;
import com.fandevv.biblioteca.entities.Usuario;
import com.fandevv.biblioteca.enums.StatusEmprestimo;
import com.fandevv.biblioteca.enums.StatusUsuario;
import com.fandevv.biblioteca.repositories.EmprestimoRepository;
import com.fandevv.biblioteca.repositories.LivroRepository;
import com.fandevv.biblioteca.repositories.MultaRepository;
import com.fandevv.biblioteca.repositories.UsuarioRepository;
import com.fandevv.biblioteca.services.exceptions.BusinessRuleException;
import com.fandevv.biblioteca.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private MultaRepository multaRepository;

    @Transactional(readOnly = true)
    public EmprestimoDTO findById(Long id) {
        Emprestimo emprestimo = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado."));
        return new EmprestimoDTO(emprestimo);
    }

    @Transactional(readOnly = true)
    public Page<EmprestimoDTO> findAll(Pageable pageable) {
        Page<Emprestimo> emprestimos = repository.findAll(pageable);
        return emprestimos.map(x -> new EmprestimoDTO(x));
    }

    @Transactional
    public EmprestimoDTO insert(EmprestimoDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuario().getId()).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado"));
        Livro livro = livroRepository.findById(dto.getLivro().getId()).orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado"));

        if(usuario.getStatus() == StatusUsuario.BLOQUEADO) {
            throw new BusinessRuleException("Usuário bloqueado");
        }

        if(livro.getQuantidadeDisponivel() == 0) {
            throw new BusinessRuleException("Não há disponibilidade para este livro");
        }

        for(Emprestimo emprestimo : usuario.getEmprestimos()) {
            if(emprestimo.getStatus() == StatusEmprestimo.ATIVO) {
                if(Objects.equals(dto.getLivro().getId(), emprestimo.getLivro().getId())) {
                    throw new BusinessRuleException("O usuário já tem emprestimo ativo para o livro " + emprestimo.getLivro().getTitulo());
                }
            }
        }

        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);

        Emprestimo entity = new Emprestimo();

        entity.setDataEmprestimo(LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault()));
        entity.setDataPrevistaDevolucao(LocalDate.now().plusDays(14));
        entity.setStatus(StatusEmprestimo.ATIVO);
        entity.setUsuario(usuario);
        entity.setLivro(livro);

        entity = repository.save(entity);

        return new EmprestimoDTO(entity);
    }

    @Transactional
    public EmprestimoDTO bookReturn(Long id) {

        Emprestimo emprestimo = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado"));
        if(emprestimo.getStatus().equals(StatusEmprestimo.DEVOLVIDO)) {
            throw new BusinessRuleException("Emprestimo já devolvido.");
        }
        emprestimo.getLivro().setQuantidadeDisponivel(emprestimo.getLivro().getQuantidadeDisponivel() + 1);
        emprestimo.setDataDevolucao(LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault()));

        if(emprestimo.getDataDevolucao().isAfter(emprestimo.getDataPrevistaDevolucao())) {
            LocalDate dataDevolucao = emprestimo.getDataDevolucao();
            LocalDate dataPrevistaDevolucao = emprestimo.getDataPrevistaDevolucao();
            long dias = ChronoUnit.DAYS.between(dataPrevistaDevolucao, dataDevolucao);
            double valorAPagar = dias * 1.00;
            Multa multa = new Multa();
            multa.setValor(valorAPagar);
            multa.setEmprestimo(emprestimo);
            multaRepository.save(multa);
            Usuario usuario = emprestimo.getUsuario();
            usuario.setStatus(StatusUsuario.BLOQUEADO);
            usuarioRepository.save(usuario);
        }

        emprestimo.setStatus(StatusEmprestimo.DEVOLVIDO);
        emprestimo = repository.save(emprestimo);
        return new EmprestimoDTO(emprestimo);
    }
}
