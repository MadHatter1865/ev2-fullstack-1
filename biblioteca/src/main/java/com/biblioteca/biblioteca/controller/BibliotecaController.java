package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.model.Biblioteca;
import com.biblioteca.biblioteca.service.BibliotecaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/biblioteca") //perdon profe  a veces se me olvida como hacer una parte del codigo y copio algunas de los trabajos

public class BibliotecaController {

    @Autowired
    private BibliotecaService bibliotecaService;

    @GetMapping
    public ResponseEntity<List<Biblioteca>> Listar(){
        List<Biblioteca> bibliotecas = bibliotecaService.findAll();
        if (bibliotecas.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(bibliotecas);

    }
    @PostMapping
    public ResponseEntity<Biblioteca> guardar(@RequestBody Biblioteca biblioteca){
        Biblioteca libroNuevo = bibliotecaService.save(biblioteca);
        return ResponseEntity.status(HttpStatus.CREATED).body(libroNuevo);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Biblioteca> buscar(@PathVariable Integer id){
        try {
            Biblioteca biblioteca =bibliotecaService.findById(id);
            return ResponseEntity.ok(biblioteca);
        } catch (Exception e) {
            return  ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Biblioteca> actualizar(@PathVariable Integer id, @RequestBody Biblioteca biblioteca){
        try {
            Biblioteca bib = bibliotecaService.findById(id);
            bib.setId(id);
            bib.setNombreLibro(biblioteca.getNombreLibro());
            bib.setAutorLibro(biblioteca.getAutorLibro());
            bib.setFechaPedidoLibro(biblioteca.getFechaPedidoLibro());

            bibliotecaService.save(bib);
            return ResponseEntity.ok(biblioteca);
        }catch ( Exception e ){
            return ResponseEntity.notFound().build();
        }
    }






}
