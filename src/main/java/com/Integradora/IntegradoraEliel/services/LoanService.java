package com.Integradora.IntegradoraEliel.services;


import com.Integradora.IntegradoraEliel.datastructures.Node;
import com.Integradora.IntegradoraEliel.datastructures.SinglyLinkedList;
import com.Integradora.IntegradoraEliel.models.Book;
import com.Integradora.IntegradoraEliel.models.HistoryAction;
import com.Integradora.IntegradoraEliel.models.Loan;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class LoanService {
    private SinglyLinkedList<Loan> loans = new SinglyLinkedList<>();
    private Long nextId = 1L;
    private BookService bookService;
    private HistoryService historyService;

    //Constructor a ver aqui tengo entendido que srping iyecta las dependencias automáticamente
    //en español inyecta los servicios de libros y de historial para que pueda usarlos
    public LoanService(BookService bookService, HistoryService historyService ) {
        this.bookService = bookService;
        this.historyService = historyService;
    }

    //Aqui voy a crear un prestamo de libro
    public Object createLoan(Long userId, Long bookId) {
        Book book = bookService.getBookById(bookId);//Obtengo el libro por su ID
        if (book == null) {
            return "No pude encontrar el libro con ID: " + bookId;
        }
        if (book.getAvailableCopies() > 0) {
            Loan loan = new Loan(nextId, userId, bookId);//Creo el prestamo
            nextId++;//Incremento el ID para el siguiente prestamo
            loans.add(loan);//Agrego el prestamo a la lista
            //Actualizo las copias disponibles del libro
            book.setAvailableCopies(book.getAvailableCopies() - 1);


            //Registro la accion en el historial
            HistoryAction action = new HistoryAction("CREATE_LOAN", loan.getId(), userId, bookId);
            //Guardo las copias disponibles anteriores para poder deshacer
            action.setPreviousState(book.getAvailableCopies() + 1);
            historyService.addAction(action);

            return loan; //Retorno el prestamo creado

        } else {
            //y aqui si no hay copias disponibles agrego al usuario a la lista de espera
            book.getWaitingList().enqueue(userId);
            //Registro la accion en el historial
            HistoryAction action = new HistoryAction("ADD_TO_WAITLIST", null, userId, bookId);
            historyService.addAction(action);
            return "Usuario agregado a la lista de espera. Posicion: " + book.getWaitingList().size();
        }
    }
        //Ahora voy a devolver el prestamo creado, y si definitivamente  esto es complicado
        public String returnLoan(Long loanId){
            Loan loan = getLoanById(loanId);
            if(loan == null){
                return "No encontre el prestamo que buscas con el ID:" + loanId;
            }
            if (loan.isReturned()) {
                return "Este prestamo ya fue devuelto";
            }



            loan.setReturned(true);//Marco el prestamo como devuelto
            loan.setReturnDate(LocalDate.now());//Establezco la fecha de devolucion como la actual
            Book book = bookService.getBookById(loan.getBookId());//Obtengo el libro asociado al prestamo

            //Creo la accion de historial para la devolucion
            HistoryAction action = new HistoryAction("RETURN_LOAN", loan.getId(), loan.getUserId(), loan.getBookId());
            //Guardo el prestamo completo como estado anterior para poder restaurarlo
            action.setPreviousState(loan);
            historyService.addAction(action);//Registro la accion en el historial

            //Ahora voy a verficar si hay usuarios en la lista de espera
            if (!book.getWaitingList().isEmpty()){
                Long nextUserId = book.getWaitingList().dequeue();
                //creo un nuevo prestamo para el siguiente usuario en la lista de espera
                Loan newLoan = new Loan(nextId, nextUserId, book.getId());
                nextId ++;
                loans.add(newLoan);

                //Registro con nombre CREATE_LOAN_AUTO para saber que fue automatico
                HistoryAction autoLoanAction = new HistoryAction("CREATE_LOAN_AUTO", newLoan.getId(), nextUserId, book.getId());
                //Guardo el userId para poder re-encolarlo si se deshace
                autoLoanAction.setPreviousState(nextUserId);
                historyService.addAction(autoLoanAction);//Registro la accion de prestamo automatico en el historial
                return "Libro devuelto. Nuevo prestamo creado automaticamente para el usuario con ID: " + nextUserId;

            } else {
                book.setAvailableCopies(book.getAvailableCopies() + 1);//Si no hay usuarios en la lista de espera, aumento las copias disponibles
                return "Libro devuelto exitosamente";
            }
        }
    public Loan getLoanById(Long id){
        Node<Loan> current = loans.getHead();
        while (current != null){
            if (current.data.getId().equals(id)){
                return current.data;
            }
            current = current.next;
        }
        return null; // Si no encuentra el prestamo
    }
    //Obtengo todos los prestamos activos
    public Object[] getActiveLoans(){
        SinglyLinkedList<Loan> result = new SinglyLinkedList<>();
        Node<Loan> current = loans.getHead();//Empiezo desde la cabeza
        while (current != null) {
            //Si el prestamo no ha sido devuelto lo agrego a la lista resultado
            if (!current.data.isReturned()){
                result.add(current.data);//Agregar a la lista
            }
            current = current.next;//Sigo al siguiente nodo
        }
        return result.toArray();//Retorno como arreglo
    }
    //Obtengo los prestamos de un usuario especifico
    public Object[] getLoansByUser(Long userId){
        SinglyLinkedList<Loan> result = new SinglyLinkedList<>();
        Node<Loan> current = loans.getHead();//Empiezo desde la cabeza
        while (current != null){
            //Si el prestamo pertenece al usuario lo agrego a la lista resultado
            if (current.data.getUserId().equals(userId)){
                result.add(current.data);//Agregar a la lista
            }
            current = current.next;//Sigo al siguiente nodo
        }
        return result.toArray();
    }
    //Elimino un prestamo por su ID esot es para el UNDO
    public boolean deleteLoan(Long loanId){
        Node<Loan> current = loans.getHead();//Empiezo desde la cabeza
        int index = 0;//Indice para rastrear la posicion
        while (current != null){
            //Si encuentro el prestamo con el ID igual al que me pasaron lo elimino
            if (current.data.getId().equals(loanId)){
                loans.remove(index);//Elimino el prestamo de la lista
                return true;//Retorno true indicando que se elimino exitosamente
            }
            current = current.next;//Sigo al siguiente nodo
            index++; //Incremento el indice
        }
        return false;//Si no lo encuentro retorno false
    }
    public void restoreLoan(Loan loan){
        loan.setReturned(false);
        loan.setReturnDate(null);
    }



}
