package com.Integradora.IntegradoraEliel.models;

import com.Integradora.IntegradoraEliel.datastructures.ArrayQueue;

public class Book {

    private Long id;//Long porque puede ser un numero gradesito y lo importante puede ser null
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;
    private boolean active;
    private ArrayQueue<Long> waitingList;//Esta es la lista de espera que guardara el IDs del los usuarios

    public Book() {
        this.waitingList = new ArrayQueue<>();// Inicializo la cola de espera
        this.active = true;
    }

    // Constructor con parametros
    public Book(Long id, String title, String author, int totalCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.active = true;
        this.waitingList = new ArrayQueue<>();
    }

    // Getters y Setters - metodos para obtener y modificar los atributos

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public ArrayQueue<Long> getWaitingList() {
        return waitingList;
    }

    public void setWaitingList(ArrayQueue<Long> waitingList) {
        this.waitingList = waitingList;
    }

}
