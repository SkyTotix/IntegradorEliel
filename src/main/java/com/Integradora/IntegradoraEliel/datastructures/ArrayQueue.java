package com.Integradora.IntegradoraEliel.datastructures;
//Comenzamooooos con lo que no entiendo nada pero la doc de muredev me respalda XD
//Esto es una cola con arreglo FIFO el primero que entra es el primero que sale
public class ArrayQueue<T> {
    private Object[] array; //Esta vaina es el arreglo donde se van a guardar los elementos de la cola
    private int front; //Este es el indice del primer elemento de la cola por donde sale
    private int near;// Este es el indice del ultimo elemento de la cola por donde de le entra jaja
    private int size; //Este es el tamano actual de la cola
    private int capacity; //Esta es la capacidad maxima del arreglo que si no pasan cositas malas


    //Tipico constructor para inicializar la cola para saber cuantas le entran
    public ArrayQueue(int capacity){
        this.capacity = capacity;
        this.array = new Object[capacity];
        this.front = 0;
        this.near = -1;
        this.size = 0;
    }

    // Constructor para definir el tamano que le va a entrar jaja
    public ArrayQueue(){
        this(100); //Capacidad por defecto de 100
    }

    //Agregar elemento al final de su cola mmhmmm jajaj
    public void enqueue(T data){
        if (size == capacity){
            //Si ya se le lleno la cola no hay pedo le aumentamos el tamano
            resize();

        }
        rear = (rear + 1) % capacity;
        array[rear] = data;
        size ++;
    }




}
