package com.biblioteca.biblioteca.service;

import com.biblioteca.biblioteca.model.Biblioteca;
import com.biblioteca.biblioteca.repository.BibliotecaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional

public class BibliotecaService {

    @Autowired
    private BibliotecaRepository bibliotecaRepository;

    public List<Biblioteca> findAll() { return bibliotecaRepository.findAll(); }

    public Biblioteca findById (long id) { return bibliotecaRepository.findById(id).get();}

    public Biblioteca save(Biblioteca biblioteca) { return bibliotecaRepository.save(biblioteca); }

    public Biblioteca buscarPorNombre(String nombre) { return bibliotecaRepository.buscarPorNombre(nombre); }

    public List<Biblioteca> buscarPorAutor(String autor) { return bibliotecaRepository.buscarPorAutor(autor); }


    public void delete(Long id) {
        bibliotecaRepository.deleteById(id);
    }

}
