package com.aluracursos.forohub.domain.topico;

import com.aluracursos.forohub.domain.usuarios.Usuario;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.Optional;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Page<Topico> findAllByStatusTrue(Pageable paginacion);

    @Query("""
            select t.status
            from Topico t
            where
            t.id = :id
            """)
    Boolean findStatusById(@Param("id") Long idTopico);

    Optional<Topico> findByIdAndAutor(@NotNull Long id, Usuario autor);
}
