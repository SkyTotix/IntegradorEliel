package com.Integradora.IntegradoraEliel.datastructures;
//Una pilita con arreglo LIFO el ultimo que entra es el primero que sale como una pila de platos

public class ArrayStack<T> {
    private Object[] array;//Declaro como antes igual el arreglo para guardar datos
    private int top; //Este es el indice del tope de la pila, donde anda el ultimo elemento
    private int capacity;// Lo comento porque si pero es lo mismo definir el tamano maximo  del arreglo

    //Constructor para crear la pila vacia

    public  ArrayStack(int capacity){
        this.capacity = capacity; //Defino el tamano maximo del arreglo
        this.array = new Object[capacity]; //Creo el arreglo con ese tamano
        this.top = -1; //-1 porque no hay elementos en la pila
    }

    //Vivo de hacer comentarios jaja, es para definir el tamano maximo por defecto del arreglo
    public ArrayStack(){
        this(100);
    }
    //Agrega un elemento al tope de la pila es como el ultimo plato que pones en la pila
    public void push (T data){
        if (top == capacity - 1){
            //Como en el queue si ya esta llena la pila hay que agrandarla
            resize();
        }
        top ++; //Aumento el tope porque voy a poner un nuevo elemento
        array[top] = data; //Pongo el nuevo elemento en el tope

    }
    //Saca el elemento del tope de la pila es como sacar el ultimo plato que pusiste
    public T pop(){
        if (isEmpty()){
            return null;
        }
        T data = (T) array[top];
        array[top] = null; //Limpio la posicion del tope
        top --; //Disminuyo el tope porque saque un elemento
        return data;
    }

}
