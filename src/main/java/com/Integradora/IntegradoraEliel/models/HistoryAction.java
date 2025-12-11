package com.Integradora.IntegradoraEliel.models;
import java.time.LocalDateTime; //para manejar fechas y horas al mismo tiempo
//Esta clase sera para representar unja accion en el historial del sistema
public class HistoryAction {

    private String actionType;     // Tipo de accion: se almacenan estas acciones CREATE_LOAN, RETURN_LOAN, ADD_TO_WAITLIST
    private Long loanId;           // ID del prestamo (si aplica)
    private Long userId;           // ID del usuario
    private Long bookId;           // ID del libro
    private LocalDateTime timestamp;  // Cuando ocurrio la accion
    private Object previousState;     // Estado anterior (para poder deshacer)

    // Constructor vacio
    public HistoryAction() {
    }

    // Constructor con parametros
    public HistoryAction(String actionType, Long loanId, Long userId, Long bookId) {
        this.actionType = actionType;
        this.loanId = loanId;
        this.userId = userId;
        this.bookId = bookId;
        this.timestamp = LocalDateTime.now(); // Obtiene la fecha y hora actual
    }

    // Getters y Setters

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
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

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Object getPreviousState() {
        return previousState;
    }

    public void setPreviousState(Object previousState) {
        this.previousState = previousState;
    }

}
