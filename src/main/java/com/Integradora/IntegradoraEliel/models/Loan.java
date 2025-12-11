package com.Integradora.IntegradoraEliel.models;
import java.time.LocalDate;// Importa la clase LocalDate para manejar fechas

public class Loan {


    private Long id;
    private Long userId;      // ID del usuario que tiene el libro
    private Long bookId;      // ID del libro prestado
    private LocalDate loanDate;    // Fecha del prestamo
    private LocalDate returnDate;  // Fecha de devolucion (null si no se ha devuelto)
    private boolean returned;      // true si ya se devolvio

    public Loan() {
    }

    public Loan(Long id, Long userId, Long bookId) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.loanDate = LocalDate.now();  // Obtiene la fecha actual
        this.returned = false;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

}
