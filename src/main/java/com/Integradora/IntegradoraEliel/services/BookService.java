package com.Integradora.IntegradoraEliel.services;


//Como voy a hacer esto no lo se piensa rivers piensa

import com.Integradora.IntegradoraEliel.datastructures.SinglyLinkedList;
import com.Integradora.IntegradoraEliel.models.Book;
import org.springframework.stereotype.Service;

@Service //Primero decimos que esto es un servicio jaja
public class BookService {
    //Aqui lo que pasa es que vamos a tener una lista enlazada de Libros
    private SinglyLinkedList<Book> books = new SinglyLinkedList<>();
    //El 1L es para decir que es un Long
    private Long nextId = 1L; // Variable para asignar IDs únicos

    //Agregamos un libro
    public Book addBook(Book book){
        book.setId(nextId);
        nextId++;
        books.add(book);
        return book;
    }
}
