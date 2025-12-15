package com.Integradora.IntegradoraEliel.controllers;

import com.Integradora.IntegradoraEliel.models.Loan;
import com.Integradora.IntegradoraEliel.services.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private LoanService loanService;
    public LoanController(LoanService loanService){
        this.loanService = loanService;
    }
    //Crear un nuevo prestamo

    @PostMapping
    //Usamos un Map para recibir los IDs en el cuerpo de la solicitud
    public ResponseEntity<?> createLoan(@RequestBody Map<String, Long> body){
        Long userId= body.get("userId");
        Long bookId = body.get("bookId");
        Object result = loanService.createLoan(userId, bookId);
        return ResponseEntity.ok(result);
    }
    //Devolver un prestamo
    @PostMapping("{loanId}/return")
    public ResponseEntity<String> returnLoan(@PathVariable Long loanId){
        String result = loanService.returnLoan(loanId);
        return ResponseEntity.ok(result);
    }
    //Obtener todos los prestamos activos
    @GetMapping("/active")
    public ResponseEntity<List<Loan>> getActiveLoans() {
        return ResponseEntity.ok(loanService.getActiveLoans());
    }
    //Obtener todos los prestamos
    @GetMapping
    public ResponseEntity<List<Loan>> getAllLoans(){
        return ResponseEntity.ok(loanService.getActiveLoans());
    }
    //Obtener prestamos por usuario
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Loan>> getLoanByUser(@PathVariable Long userId){
        return ResponseEntity.ok(loanService.getLoansByUser(userId));
    }
}
