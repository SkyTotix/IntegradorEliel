package com.Integradora.IntegradoraEliel.controllers;

import com.Integradora.IntegradoraEliel.models.Book;
import com.Integradora.IntegradoraEliel.services.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reservations")

public class ReservationController {
    private BookService bookService;

    public ReservationController(BookService bookService){
        this.bookService = bookService;
    }
    //Aqui iran los endpoints para manejar las reservas de libros que vienen de BookService
    @GetMapping("/book/{bookId}")
    public ResponseEntity<?> getReservationsByBook(@PathVariable Long bookId) {
        Book book = bookService.getBookById(bookId);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        // Construimos un arreglo de mapas para representar la lista de espera con posiciones
        int size = book.getWaitingList().size();
        Object[] waitList = new Object[size];

        // Recorro la lista de espera del libro
        for (int i = 0; i < size; i++) {
            Long userId = book.getWaitingList().get(i);// Obtengo el ID del usuario en la posición i
            Map<String, Object> entry = new HashMap<>();// Creo un mapa para representar la entrada
            entry.put("position", i + 1);// Agrego la posición (empieza en 1)
            entry.put("userId", userId);// Agrego el ID del usuario al mapa
            waitList[i] = entry;// Agrego la entrada al arreglo
        }

        return ResponseEntity.ok(waitList);// Retorno la lista de espera
    }

    //cancelo la reservacion de un usuario para un libro especifico
    @DeleteMapping
    public ResponseEntity<String> cancelReservation(@RequestParam Long userId, @RequestParam Long bookId) {
        Book book = bookService.getBookById(bookId);// pido el libro por su ID
        if (book == null) {
            return ResponseEntity.notFound().build();// si no lo encuentro retorno 404
        }

        boolean removed = book.getWaitingList().remove(userId);// intento remover al usuario de la lista de espera
        if (removed) {
            return ResponseEntity.ok("Reservacion cancelada");// si lo removi retorno exito
        }
        return ResponseEntity.ok("El usuario no estaba en la lista de espera");// si no estaba retorno mensaje
    }
}
