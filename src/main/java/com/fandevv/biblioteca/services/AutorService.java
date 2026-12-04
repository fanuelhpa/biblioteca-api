package com.fandevv.biblioteca.services;

import com.fandevv.biblioteca.dto.AutorDTO;
import com.fandevv.biblioteca.entities.Autor;
import com.fandevv.biblioteca.repositories.AutorRepository;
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
public class AutorService {

    @Autowired
    private AutorRepository repository;

    @Transactional(readOnly = true)
    public List<AutorDTO> findAll() {

        List<Autor> result = repository.findAll();
        List<AutorDTO> listDto = result.stream().map(x -> new AutorDTO(x)).toList();
        return listDto;
    }

    @Transactional(readOnly = true)
    public AutorDTO findById(Long id) {
        Autor autor = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado"));
        return new AutorDTO(autor);
    }

    @Transactional
    public AutorDTO insert(AutorDTO autorDTO) {
        Autor autor = new Autor();
        copyDtoToEntity(autorDTO, autor);
        autor = repository.save(autor);
        return new AutorDTO(autor);
    }

    @Transactional
    public AutorDTO update(Long id, AutorDTO autorDTO) {
        try {
            Autor autor = repository.getReferenceById(id);
            copyDtoToEntity(autorDTO, autor);
            autor = repository.save(autor);
            return new AutorDTO(autor);
        }catch(EntityNotFoundException e) {
            throw new ResourceNotFoundException("Recurso não encontrado");
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) {
        if(!repository.existsById(id)) {
            throw new ResourceNotFoundException("Recurso não encontrado!");
        }
        try {
            repository.deleteById(id);
        } catch(DataIntegrityViolationException e) {
            throw new DatabaseException("Erro de violação de integridade referencial");
        }
    }

    private void copyDtoToEntity(AutorDTO autorDTO, Autor autor) {

        autor.setNome(autorDTO.getNome());
        autor.setNacionalidade(autorDTO.getNacionalidade());
    }
}
