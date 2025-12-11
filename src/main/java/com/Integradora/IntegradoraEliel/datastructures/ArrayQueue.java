package com.Integradora.IntegradoraEliel.datastructures;

import com.sun.jdi.request.BreakpointRequest;

//Comenzamooooos con lo que no entiendo nada pero la doc de muredev me respalda XD
//Esto es una cola con arreglo FIFO el primero que entra es el primero que sale
public class ArrayQueue<T> {
    private Object[] array; //Esta vaina es el arreglo donde se van a guardar los elementos de la cola
    private int front; //Este es el indice del primer elemento de la cola por donde sale
    private int rear;// Este es el indice del ultimo elemento de la cola por donde de le entra jaja
    private int size; //Este es el tamano actual de la cola
    private int capacity; //Esta es la capacidad maxima del arreglo que si no pasan cositas malas


    //Tipico constructor para inicializar la cola para saber cuantas le entran
    public ArrayQueue(int capacity){
        this.capacity = capacity;
        this.array = new Object[capacity];
        this.front = 0;
        this.rear = -1;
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
        //COMO DATO SEGUN UN CURSITO QUE ANDO VIENDO EL '%' ME AYUDA A VOLVER A EMPEZAR EL ARREGLO
        //CUANDO LLEGA AL FINAL ASI QUE NO SE SALE COMO QUE DEL RANGO NO ENTIENDO MUY BIEN COMO FUNCIONA
        //PERO FUNCIONA JAJAJA Y SI MOUREDEV LO DICE PUES ASI SERA
        rear = (rear + 1) % capacity;
        array[rear] = data;
        size ++;
    }
    //Le sacamos el elemnto del frente de la cola (che lista golosa)

    public T dequeue(){
        if (isEmpty()){
            return null;
        }
        T data = (T) array[front];
        array[front] = null;
        front = (front + 1) % capacity;
        //los guiones del size son para que no de error al restar segun mouredev
        size --;
        return data;
    }

    //Ahora le voy a ver el que trae enfrente a la lista sin sacarlo
    public T peek(){
        if (isEmpty()){
            return null;
        }
        return (T) array[front];
    }
    //Checo que no este vacia
    public boolean isEmpty(){
        return size == 0;
    }
    //Checo el tamano actual de la cola
    public int size(){
        return size;
    }

    //Busco la posicion de un elemento en la cola para devolver su indice
    public int indexOf(T data){
        for (int i = 0; i < size; i++){
            int index = (front + i) % capacity;
            //Aqui comparo si el elemento en esa posicion es igual al que ando buscando
            if (array[index] != null && array[index].equals(data)){
                return i;
            }
        }
        return -1; //No lo encontro
    }
    //Creo un meotodo para eliminar un elemento en concreto de la cola
    public boolean remove(T data){
        int pos = indexOf(data);
        if (pos == -1){
            return false; //No lo encontro
        }
        //Desplazo los elementos hacia adelante desde la posicion encontrada
        for (int i = pos; i < size - 1; i++){
            int currentIndex = (front + i) % capacity;//Indice actual
            int nextIndex = (front + i + 1) % capacity;//Indice siguiente
            array[currentIndex] = array[nextIndex];//Desplazo los elementos hacia adelante
        }
        array[(front + size - 1)% capacity] = null;//Limpio la ultima posicion
        rear = (rear - 1 + capacity) % capacity;//Actualizo el indice del final de la cola
        size --;//Disminuyo el tamano
        return true;
    }

    //Oto metodo pero para aumentar el tamano del arreglo
    private void resize(){
         int newCapacity = capacity * 2;//esto lo hago para duplicar el tamano del arreglo
         Object[] newArray = new Object[newCapacity];
         for (int i = 0; i < size; i++){
             newArray[i] = array[(front + i) % capacity];
         }
         array = newArray;//Asigno el nuevo arreglo al viejo
         front= 0; //El frente ahora es 0 porque copie toditito desde el inicio
         rear = size - 1; //-1 porque el indice empieza en 0
         capacity = newCapacity;
    }
    public T get(int index){
        if (index < 0 || index >= size ){
            return null;
        }
        // Uso el mismo truco del modulo para encontrar el indice correcto en el arreglo circular
        return (T) array[(front + index) % capacity];
    }





}
