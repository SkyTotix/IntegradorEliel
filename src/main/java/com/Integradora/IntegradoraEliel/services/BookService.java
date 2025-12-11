package com.Integradora.IntegradoraEliel.services;


//Como voy a hacer esto no lo se piensa rivers piensa

import com.Integradora.IntegradoraEliel.datastructures.Node;
import com.Integradora.IntegradoraEliel.datastructures.SinglyLinkedList;
import com.Integradora.IntegradoraEliel.models.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;



@Service //Primero decimos que esto es un servicio jaja
public class BookService {
    //Aqui lo que pasa es que vamos a tener una lista enlazada de Libros
    private SinglyLinkedList<Book> books = new SinglyLinkedList<>();
    //El 1L es para decir que es un Long
    private Long nextId = 1L; // Variable para asignar IDs únicos

    //Agregamos un libro
    public Book addBook(Book book) {
        book.setId(nextId);
        nextId++;
        books.add(book);
        return book;
    }

    //A ver este metodo obtiene todos los libros pero solo los activos
    //Osea los que no han sido eliminados logicamente
    public List<Book> getAllBooks() {
        List<Book> result = new ArrayList<>();//Aqui guardo en esta nueva lista los libros activos
        Node<Book> current = books.getHead();//Paso a recorrer la lista enlazada desde la cabeza

        while (current != null) {
            //si el libro esta activo lo agrego a la lista resultado
            if (current.data.isActive()) {
                result.add(current.data);
            }
            current = current.next;//Paso al siguiente nodo
        }
        return result;//Retorno la lista de libros activos
    }

    public Book getBookById(Long id) {
        Node<Book> current = books.getHead();
        while (current != null) {
            //Esto anda medio complicado pero especificamente compara los IDs
            //despues el libro que tenga el ID igual al que le pasamos lo retorna
            //Si no lo encuentra retorna null
            if (current.data.getId().equals(id)){
                return current.data;
            }
            current = current.next;
        }
        return null; //Si no encuentra el libro
    }
}
