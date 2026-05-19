package com.biblioteca.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "biblioteca")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Biblioteca {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = true)
    private Date fechaPedidoLibro;

    @Column(nullable = false)
    private String nombreLibro;

    @Column(nullable = false)
    private String autorLibro;
}
