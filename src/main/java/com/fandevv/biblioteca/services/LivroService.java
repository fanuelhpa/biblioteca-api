package com.fandevv.biblioteca.services;

import com.fandevv.biblioteca.dto.LivroDTO;
import com.fandevv.biblioteca.entities.Autor;
import com.fandevv.biblioteca.entities.Categoria;
import com.fandevv.biblioteca.entities.Livro;
import com.fandevv.biblioteca.repositories.AutorRepository;
import com.fandevv.biblioteca.repositories.CategoriaRepository;
import com.fandevv.biblioteca.repositories.LivroRepository;
import com.fandevv.biblioteca.services.exceptions.DatabaseException;
import com.fandevv.biblioteca.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Transactional(readOnly = true)
    public Page<LivroDTO> findAll(Pageable pageable) {
        Page<Livro> result = repository.findAll(pageable);
        return result.map(x -> new LivroDTO(x));
    }

    @Transactional(readOnly = true)
    public LivroDTO findById(Long id) {
        Livro livro = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado"));
        return new LivroDTO(livro);
    }

    @Transactional(readOnly = true)
    public Page<LivroDTO> findLivrosByParams(String titulo, Long autorId, Long categoriaId, Pageable pageable) {
        Page<Livro> result = repository.searchLivroByParams(titulo, autorId, categoriaId, pageable);
        return result.map(x -> new LivroDTO(x));
    }

    @Transactional
    public LivroDTO insert(LivroDTO dto) {

        try {
            Livro livro = new Livro();
            livro.setTitulo(dto.getTitulo());
            livro.setIsbn(dto.getIsbn());
            livro.setAnoPublicacao(dto.getAnoPublicacao());
            livro.setQuantidadeTotal(dto.getQuantidadeTotal());
            livro.setQuantidadeDisponivel(dto.getQuantidadeDisponivel());

            Autor autor = autorRepository.getReferenceById(dto.getAutor().getId());
            Categoria categoria = categoriaRepository.getReferenceById(dto.getCategoria().getId());

            livro.setAutor(autor);
            livro .setCategoria(categoria);

            livro = repository.save(livro);

            return new LivroDTO(livro);
        } catch(DataIntegrityViolationException e) {
            throw new DatabaseException("O isbn deve ser único");
        }
    }

    @Transactional
    public LivroDTO update(Long id, LivroDTO dto) {
        try {
            Livro livro = repository.getReferenceById(id);
            livro.setQuantidadeTotal(dto.getQuantidadeTotal());
            livro.setQuantidadeDisponivel(dto.getQuantidadeDisponivel());

            Categoria categoria = categoriaRepository.getReferenceById(dto.getCategoria().getId());
            livro.setCategoria(categoria);

            livro = repository.save(livro);
            return new LivroDTO(livro);

        } catch(EntityNotFoundException e) {
            throw new ResourceNotFoundException("Recurso não encontrado");
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if(!repository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não encontrado");
        }
        try {
            repository.deleteById(id);
        } catch(DataIntegrityViolationException e) {
            throw new DatabaseException("Erro de violação de integridade referencial");
        }
    }
}
