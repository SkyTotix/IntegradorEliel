package com.Integradora.IntegradoraEliel.controllers;


import com.Integradora.IntegradoraEliel.services.BookService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//indica que esta clase maneja peticiones a la API REST
@RequestMapping("/books")//ruta base para todas las peticiones relacionadas con libros, esto ya lo veo en scalar
public class BookController {
    private BookService bookService;

    //Constructor para inyectar el servicio de libros
    public BookController(BookService bookService){
        this.bookService = bookService;
    }

}
