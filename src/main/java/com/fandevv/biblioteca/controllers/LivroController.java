package com.fandevv.biblioteca.controllers;

import com.fandevv.biblioteca.dto.LivroDTO;
import com.fandevv.biblioteca.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/livros")
public class LivroController {

    @Autowired
    private LivroService service;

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
}
