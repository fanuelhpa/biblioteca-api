package com.fandevv.biblioteca.services;

import com.fandevv.biblioteca.dto.EmprestimoDTO;
import com.fandevv.biblioteca.entities.Emprestimo;
import com.fandevv.biblioteca.entities.Livro;
import com.fandevv.biblioteca.entities.Usuario;
import com.fandevv.biblioteca.repositories.EmprestimoRepository;
import com.fandevv.biblioteca.repositories.LivroRepository;
import com.fandevv.biblioteca.repositories.UsuarioRepository;
import com.fandevv.biblioteca.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LivroRepository livroRepository;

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
        Emprestimo entity = new Emprestimo();
        entity.setDataEmprestimo(dto.getDataEmprestimo());
        entity.setDataPrevistaDevolucao(dto.getDataPrevistaDevolucao());
        entity.setDataDevolucao(dto.getDataDevolucao());
        entity.setStatus(dto.getStatus());

        Usuario usuario = usuarioRepository.getReferenceById(dto.getUsuario().getId());
        Livro livro = livroRepository.getReferenceById(dto.getLivro().getId());

        entity.setUsuario(usuario);
        entity.setLivro(livro);

        entity = repository.save(entity);

        return new EmprestimoDTO(entity);
    }
}
