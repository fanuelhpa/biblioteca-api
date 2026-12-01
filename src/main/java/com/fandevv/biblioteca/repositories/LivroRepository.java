package com.fandevv.biblioteca.repositories;

import com.fandevv.biblioteca.entities.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    @Query(value = """
        SELECT l FROM Livro l
        JOIN FETCH l.autor
        JOIN FETCH l.categoria
        WHERE UPPER(l.titulo) LIKE UPPER(CONCAT('%', :titulo, '%'))
        AND l.autor.id = :autorId
        AND l.categoria.id = :categoriaId
        """,
            countQuery = """
            SELECT COUNT(l) FROM Livro l
            WHERE UPPER(l.titulo) LIKE UPPER(CONCAT('%', :titulo, '%'))
            AND l.autor.id = :autorId
            AND l.categoria.id = :categoriaId
           """
    )
    Page<Livro> searchLivroByParams(String titulo, Long autorId, Long categoriaId, Pageable pageable);

}
