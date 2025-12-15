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
    //Obtiene el libro por ID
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
    //A ver a ver aqui lo que hacemos es actualizar un libro
    public Book updateBook(Long id, Book newData){
        Book book = getBookById(id);//Buscamos el libro por ID
        if (book != null) {
            book.setTitle(newData.getTitle());//Actualizamos los datos del libro
            book.setAuthor(newData.getAuthor());//como el titulo, autor, etc
            book.setTotalCopies(newData.getTotalCopies());//segun los nuevos datos que le pasamos
            book.setAvailableCopies(newData.getAvailableCopies());//Actualizamos las copias disponibles
            book.setActive(newData.isActive());//Actualizamos el estado activo/inactivo
            //Finalmente retornamos el libro actualizado
            return book;
        }
        return null; // Si no encuentra el libro
    }
    //Este metodo actualiza el estado activo/inactivo del libro
    //Para que no se elimine fisicamente sino logicamente y eso significa que no aparecera en las listas
    public Book updateStatus(Long id, boolean active){
        Book book = getBookById(id);//Buscamos el libro por ID
        if (book != null) {
            book.setActive(active);//Actualizamos el estado del libro
            return book;
        }
        return null; // Si no encuentra el libro
    }
    //Metodo para buscar libros por titulo
    public List<Book> searchByTitle(String title){
        List<Book> result = new ArrayList<>();//Aqui guardo los libros que coincidan con la busqueda
        Node<Book> current = books.getHead();//Empiezo a recorrer la lista desde la cabeza
        while (current != null){

            //toLowerCase es para que pueda buscar el libro sin que importe mayusculas o minusculas
            //aqui verifico que el libro este activo y que el titulo contenga la cadena que le pasamos
            if (current.data.isActive() && current.data.getTitle().toLowerCase().contains(title.toLowerCase()))
            {
                result.add(current.data);//Si coincide lo agrego a la lista resultado
            }
            current = current.next;//Paso al siguiente nodo
        }
        return result;//Retorno la lista de libros que coinciden con la busqueda
    }
}
