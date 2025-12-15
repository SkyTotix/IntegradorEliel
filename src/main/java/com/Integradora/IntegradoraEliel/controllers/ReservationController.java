package com.Integradora.IntegradoraEliel.controllers;

import com.Integradora.IntegradoraEliel.models.Book;
import com.Integradora.IntegradoraEliel.services.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
        // construi una lista de mapas para representar la lista de espera con posiciones
        List<Map<String, Object>> waitList = new ArrayList<>();
        int position = 1; // Posición inicial en la lista de espera
        // Recorro la lista de espera del libro
        for (int i = 0; i < book.getWaitingList().size(); i++) {
            Long userId = book.getWaitingList().get(i);// Obtengo el ID del usuario en la posición i
            Map<String, Object> entry = new HashMap<>();// Creo un mapa para representar la entrada
            entry.put("position", position);// Agrego la posición y el ID del usuario al mapa
            entry.put("userId", userId);// Agrego el ID del usuario al mapa
            waitList.add(entry);// Agrego la entrada a la lista de espera
            position++;// Incremento la posición
        }

        return ResponseEntity.ok(waitList);// Retorno la lista de espera
    }

    // DELETE /api/reservations?userId=1&bookId=2 - Cancelar reservacion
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
