package com.Integradora.IntegradoraEliel.datastructures;
//Ahora si esta esa la cadena de nodos jajaj
public class SinglyLinkedList<T> {
    private Node<T> head; //Con esto voy apuntar al primer nodo de la lista
    private int size; //Aqui cuantos elementos tiene la lista
    //Mi constructor vacio para crear la lista vacia
    public SinglyLinkedList(){
        this.head = null;
        this.size = 0;

    }
    //Agrega un elemento al final de la lista
    public void add(T data){
        Node<T> nuevoNodo = new Node<>(data);
        //Si la lista esta vacia agarra el primer nodo que se cree para ponerlo
        // como el primer nodo de la lista
        if(head == null){
            head = nuevoNodo;
        } else {
            //Si no esta vacia, busca el ultimo nodo
            Node<T> actual = head;
            while(actual.next != null){
                actual = actual.next;
            }
            // Conectamos el ultimo nodo con el nuevo
            actual.next = nuevoNodo;
        }
        //Aqui solo pues se va aumentando el tamano de la lista
        size ++;


    }

}
