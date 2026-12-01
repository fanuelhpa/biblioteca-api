package com.fandevv.biblioteca.services;

import com.fandevv.biblioteca.dto.LivroDTO;
import com.fandevv.biblioteca.entities.Livro;
import com.fandevv.biblioteca.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;

    @Transactional(readOnly = true)
    public Page<LivroDTO> findLivrosByParams(String titulo, Long autorId, Long categoriaId, Pageable pageable) {
        Page<Livro> result = repository.searchLivroByParams(titulo, autorId, categoriaId, pageable);
        return result.map(x -> new LivroDTO(x));
    }
}
