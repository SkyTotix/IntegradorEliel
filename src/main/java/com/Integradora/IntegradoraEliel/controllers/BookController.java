package com.Integradora.IntegradoraEliel.controllers;


import com.Integradora.IntegradoraEliel.models.Book;
import com.Integradora.IntegradoraEliel.services.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController//indica que esta clase maneja peticiones a la API REST
@RequestMapping("/api/books")//ruta base para todas las peticiones relacionadas con libros, esto ya lo veo en scalar
public class BookController {
    private BookService bookService;

    //Constructor para inyectar el servicio de libros
    public BookController(BookService bookService){
        this.bookService = bookService;
    }
    // POST /books esto crea un nuevo libro y lo agrega al sistema
    @PostMapping("")
    //El @RequestBody indica que el libro viene en el cuerpo de la peticion
    //en espanol estamos diciendo que el metodo createBook maneja las peticiones POST a /books
    //y espera un objeto Book en el cuerpo de la peticion para crear un nuevo libro
    public ResponseEntity<Book> createBook(@RequestBody Book book){
        Book created = bookService.addBook(book);//Aqui llamamos al servicio para agregar el libro
        return ResponseEntity.ok(created);//Retornamos una respuesta con el libro creado
    }
    //GET /api/books esto obtiene todos los libros disponibles en el sistema
    @GetMapping
    //El metodo getAllBooks maneja las peticiones GET a /books y retorna una lista de todos los libros
    //en espanol estamos diciendo que este metodo responde a las peticiones GET a /books
    //y devuelve una lista de todos los libros disponibles (ahora como arreglo)
    public ResponseEntity<?> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());//Llamamos al servicio para obtener todos los libros y retornamos la respuesta
    }
    //GET /api/books/{id} esto obtiene un libro por su ID
    //en espanol estamos diciendo que este metodo maneja las peticiones GET a /books/{id}
    //donde {id} es un parametro de ruta que representa el ID del libro que queremos obtener
   @GetMapping ("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id){
        //aqui usamos el servicio para obtener el libro por su ID
        Book book = bookService.getBookById(id);
        if(book != null){
            return ResponseEntity.ok(book);//Si encontramos el libro retornamos el libro
        }
        return ResponseEntity.notFound().build();//Si no lo encontramos retornamos un 404 error
   }
    //PUT /api/books/{id} esto actualiza el estado del librito por su ID
   @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book){
       //Aqui usamos el servicio para actualizar el libro
        Book updated = bookService.updateBook(id, book);
        if(updated != null){
            return ResponseEntity.ok(updated);//Si se actualizo retornamos el libro actualizado
        }
        return ResponseEntity.notFound().build();//Si no encontramos el libro retornamos un 404 error
   }

   //con este solo actualizamos el estado activo/inactivo del libro
   @PatchMapping("/{id}/status")
   public ResponseEntity<Book> updateBookStatus(@PathVariable Long id, @RequestBody Map<String, Boolean> body){
       Boolean active = body.get("active");
       if (active == null) {
           return ResponseEntity.badRequest().build();
       }
       Book updated = bookService.updateStatus(id, active);
       if(updated != null){
           return ResponseEntity.ok(updated);
       }
       return ResponseEntity.notFound().build();
   }

   @GetMapping("/search")
    public ResponseEntity<?> searchByTitle(@RequestParam String title){
        return ResponseEntity.ok(bookService.searchByTitle(title));
   }


}
