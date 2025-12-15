package com.Integradora.IntegradoraEliel.controllers;

import com.Integradora.IntegradoraEliel.models.Book;
import com.Integradora.IntegradoraEliel.models.HistoryAction;
import com.Integradora.IntegradoraEliel.services.BookService;
import com.Integradora.IntegradoraEliel.services.HistoryService;
import com.Integradora.IntegradoraEliel.services.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Integradora.IntegradoraEliel.models.Loan;

@RestController
@RequestMapping("/api/history")
public class HistoryController {
    private HistoryService historyService;
    private LoanService loanService;
    private BookService bookService;
    //Inyecto los servicios necesarios

    public HistoryController(HistoryService historyService, LoanService loanService, BookService bookService){
        this.historyService = historyService;
        this.loanService = loanService;
        this.bookService = bookService;
    }
    // Este endpoint obtiene todo el historial de acciones
    @GetMapping
    public ResponseEntity<?> getHistory(){
        return ResponseEntity.ok(historyService.getAll());
    }
    // Este endpoint deshace la ultima accion realizada
    @PostMapping("/undo")
    public ResponseEntity<?> undoLastAction(){
        HistoryAction lastAction = historyService.undo();

        if (lastAction == null) {
            return ResponseEntity.ok("No hay acciones para deshacer");
        }
        //Este swithc deshace la ultima accion dependiendo del tipo de accion
        //ahora en español es como un deshacer en un editor de texto
        switch (lastAction.getActionType()) {
            case "CREATE_LOAN":
                // Deshago el prestamo, eliminando el prestamo y restaurando la copia del libro
                loanService.deleteLoan(lastAction.getLoanId());
                Book book1 = bookService.getBookById(lastAction.getBookId());
                book1.setAvailableCopies(book1.getAvailableCopies() + 1);
                return ResponseEntity.ok("Prestamo deshecho");

            case "RETURN_LOAN":
                // Deshago la devolucion, restaurando el prestamo y reduciendo la copia del libro
                Loan loan = loanService.getLoanById(lastAction.getLoanId());
                loanService.restoreLoan(loan);
                Book book2 = bookService.getBookById(lastAction.getBookId());
                book2.setAvailableCopies(book2.getAvailableCopies() - 1);
                return ResponseEntity.ok("Devolucion deshecha");

            case "ADD_TO_WAITLIST":
                // Deshago la adicion a la lista de espera, removiendo al usuario de la lista
                Book book3 = bookService.getBookById(lastAction.getBookId());
                book3.getWaitingList().remove(lastAction.getUserId());
                return ResponseEntity.ok("Reservacion deshecha");

            default:
                return ResponseEntity.ok("Accion desconocida");// En caso de accion desconocida
        }
    }
}
