package com.fandevv.biblioteca.controllers;

import com.fandevv.biblioteca.dto.LivroDTO;
import com.fandevv.biblioteca.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/api/livros")
public class LivroController {

    @Autowired
    private LivroService service;

    @GetMapping
    public ResponseEntity<Page<LivroDTO>> findAll(Pageable pageable) {
        Page<LivroDTO> pageDTO = service.findAll(pageable);
        return ResponseEntity.ok(pageDTO);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<LivroDTO> findById(@PathVariable Long id) {
        LivroDTO dto = service.findById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping(value = "/buscar")
    public ResponseEntity<Page<LivroDTO>> findLivroByParams(
            @RequestParam(defaultValue = "") String titulo,
            @RequestParam(defaultValue = "") Long autorId,
            @RequestParam(defaultValue = "") Long categoriaId,
            Pageable pageable
    ) {
        Page<LivroDTO>pageDTO = service.findLivrosByParams(titulo, autorId, categoriaId, pageable);
        return ResponseEntity.ok(pageDTO);
    }

    @PostMapping
    public ResponseEntity<LivroDTO> insert(@RequestBody LivroDTO dto) {
        dto = service.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<LivroDTO> update(@PathVariable Long id, @RequestBody LivroDTO livroDto) {
        livroDto = service.update(id, livroDto);
        return ResponseEntity.ok(livroDto);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
