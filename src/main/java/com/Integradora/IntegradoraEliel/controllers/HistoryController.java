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
    // aca obtengo todo el historial de acciones
    @GetMapping
    public ResponseEntity<?> getHistory(){
        return ResponseEntity.ok(historyService.getAll());
    }
    // Este endpoint deshace la ultima accion realizada
    @PostMapping("/undo")
    public ResponseEntity<?> undoLastAction(){
        if (historyService.isEmpty()) {
            return ResponseEntity.ok("No hay acciones para deshacer");
        }

        HistoryAction lastAction = historyService.undo();

        if (lastAction == null) {
            return ResponseEntity.ok("No hay acciones para deshacer");
        }

        //Este switch deshace la ultima accion dependiendo del tipo de accion
        //ahora en español es como un deshacer en un editor de texto
        switch (lastAction.getActionType()) {
            case "CREATE_LOAN":
                // Deshago el prestamo, eliminando el prestamo y restaurando la copia del libro
                loanService.deleteLoan(lastAction.getLoanId());
                Book book1 = bookService.getBookById(lastAction.getBookId());
                book1.setAvailableCopies(book1.getAvailableCopies() + 1);
                return ResponseEntity.ok("Prestamo deshecho. Copias disponibles restauradas.");

            case "RETURN_LOAN":
                // Deshago la devolucion, restaurando el prestamo
                Loan loan = loanService.getLoanById(lastAction.getLoanId());
                if (loan != null) {
                    loanService.restoreLoan(loan);
                }
                Book book2 = bookService.getBookById(lastAction.getBookId());
                // verifico si hay alguien en la cola de espera:
                // Si la cola no esta vacia significa que al deshacer
                // ya re-encolamos al usuario, entonces no debemos restar copias.
                if (book2.getWaitingList().isEmpty()) {
                    // solo si la cola esta vacia, significa que al devolver se sumo 1 copia
                    // entonces al deshacer debemos restar 1 copia
                    book2.setAvailableCopies(book2.getAvailableCopies() - 1);
                }
                return ResponseEntity.ok("Devolucion deshecha. Prestamo restaurado.");

            case "ADD_TO_WAITLIST":
                // Deshago la adicion a la lista de espera, removiendo al usuario de la lista
                Book book3 = bookService.getBookById(lastAction.getBookId());
                book3.getWaitingList().remove(lastAction.getUserId());
                return ResponseEntity.ok("Reservacion deshecha. Usuario removido de la lista de espera.");

            case "CREATE_LOAN_AUTO":
                // Deshago el prestamo automatico: elimino el prestamo y re-encolo al usuario
                loanService.deleteLoan(lastAction.getLoanId());
                Book book4 = bookService.getBookById(lastAction.getBookId());
                // Vuelvo a encolar al usuario que tenia el prestamo automatico
                Long userIdToRequeue = lastAction.getUserId();
                // Lo pongo al frente de la cola (deberia ser el primero)
                // Como no tenemos un metodo para insertar al frente, usamos enqueue
                // pero guardamos el estado para que sea consistente
                book4.getWaitingList().enqueue(userIdToRequeue);
                return ResponseEntity.ok("Prestamo automatico deshecho. Usuario re-encolado en lista de espera.");

            default:
                return ResponseEntity.ok("Accion desconocida: " + lastAction.getActionType());
        }
    }
}
