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
    // Consigue el elemento por su posicion atravez del indice
    public T get(int index){
        //Si se cumple esto retorno vacio porque no puede existir ese indice jaja
        if(index < 0 || index >= size){
            return null;
        }
        //Si no pues recorro la lista para llegar a su indice que quiero y retorno lo que tiene adentro
        Node<T> actual = head;
        for(int i = 0; i < index; i++){
            actual = actual.next;
        }
        return actual.data;

    }
    //Elimina un elemento por su posicion al igual que mas arrbita por su indice
    public T remove(int index){
        if (index < 0 || index >= size){
            return null;
        }
        T removed;
        if (index == 0){
            //si es el primer elemento solo avanzo la cabeza al siguiente nodo
            removed = head.data;
            head = head.next;
        } else {
            //Busco el nodo anterior al que quiero eliminar para conectar su siquiente con el siguiente
            //del que quiero eliminar
            Node<T> actual = head;
            for (int i = 0; i < index - 1; i++){
                actual = actual.next;
            }
            removed = actual.next.data;
            actual.next = actual.next.next;
        }
        size --;
        return removed;
    }
    // Devuelve el tamano de la lista
    public int size(){
        return size;
    }
    //Verifica si la lista esta vacia
    public boolean isEmpty() {
        return size == 0;
    }
    //Obtengo el primer nodo para que pueda recorrer la lista
    public Node<T> getHead(){
        return head;
    }

    //con esto transformo  la lista enlazada a un arreglo para poder retornarla en las respuestas HTTP
    public Object[] toArray(){
        Object[] result = new Object[size];
        Node<T> actual = head;
        int i = 0;
        while (actual != null){
            result[i] = actual.data;
            actual = actual.next;
            i++;
        }
        return result;
    }
    //PSDT maldito sonnar cube a veces ayua y otras no jajajaaj
}
