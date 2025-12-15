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

        List<Map<String, Object>> waitList = new ArrayList<>();
        int position = 1;
        for (int i = 0; i < book.getWaitingList().size(); i++) {
            Long userId = book.getWaitingList().get(i);
            Map<String, Object> entry = new HashMap<>();
            entry.put("position", position);
            entry.put("userId", userId);
            waitList.add(entry);
            position++;
        }

        return ResponseEntity.ok(waitList);
    }

    // DELETE /api/reservations?userId=1&bookId=2 - Cancelar reservacion
    @DeleteMapping
    public ResponseEntity<String> cancelReservation(@RequestParam Long userId, @RequestParam Long bookId) {
        Book book = bookService.getBookById(bookId);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }

        boolean removed = book.getWaitingList().remove(userId);
        if (removed) {
            return ResponseEntity.ok("Reservacion cancelada");
        }
        return ResponseEntity.ok("El usuario no estaba en la lista de espera");
    }
}
