package com.biblioteca.biblioteca.repository;

import com.biblioteca.biblioteca.model.Biblioteca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BibliotecaRepository extends JpaRepository<Biblioteca, Long> {
    @Query("SELECT b FROM Biblioteca b WHERE b.autorLibro= :autor")
    List<Biblioteca> buscarPorAutor(@Param("autor") String autor);

    @Query("SELECT b FROM Biblioteca b WHERE b.nombreLibro = :nombre")
    Biblioteca buscarPorNombre(@Param("nombre") String nombre);
}
