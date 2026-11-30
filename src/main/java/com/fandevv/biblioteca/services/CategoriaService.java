package com.fandevv.biblioteca.services;

import com.fandevv.biblioteca.dto.CategoriaDTO;
import com.fandevv.biblioteca.entities.Categoria;
import com.fandevv.biblioteca.repositories.CategoriaRepository;
import com.fandevv.biblioteca.services.exceptions.DatabaseException;
import com.fandevv.biblioteca.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    @Transactional(readOnly = true)
    public List<CategoriaDTO> findAll() {
        List<Categoria> result = repository.findAll();
        return result.stream().map(x -> new CategoriaDTO(x)).toList();
    }

    @Transactional(readOnly = true)
    public CategoriaDTO findById(Long id) {
        Categoria categoria = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado"));
        return new CategoriaDTO(categoria);
    }

    @Transactional
    public CategoriaDTO insert(CategoriaDTO categoriaDTO) {
        Categoria categoria = new Categoria();
        copyCategoriaDtoTOCategoria(categoriaDTO, categoria);
        categoria = repository.save(categoria);
        return new CategoriaDTO(categoria);
    }

    @Transactional
    public CategoriaDTO update(Long id, CategoriaDTO categoriaDTO) {
        try {
            Categoria categoria = repository.getReferenceById(id);
            copyCategoriaDtoTOCategoria(categoriaDTO, categoria);
            categoria = repository.save(categoria);
            return new CategoriaDTO(categoria);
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
            throw new DatabaseException("Erro de integridade referencial");
        }
    }

    private void copyCategoriaDtoTOCategoria(CategoriaDTO dto, Categoria cat) {
        cat.setNome(dto.getNome());
        cat.setDescricao(dto.getDescricao());
    }
}
