package com.Integradora.IntegradoraEliel.datastructures;


//Esta clase es el nodo que voy a usar como eslabon
//Guarda un dato que es generico y despues hace referencia al siguiente nodo de ahi el porque es como un eslabon

public class Node<T> {
    //T significa que puede guardar cualquier tipo de dato
    public T data; //El datito que guarda este nod ejem. un librito en el contexto de este proyecto
    public Node<T> next; //Este es para que el nodo apunte al siguiente nodo
    //El constructor se va a llamar cuando creemos un nuevo nodito
    public Node(T data){
        this.data = data;
        this.next = null;// No va apuntar a nada al principio
    }
}
