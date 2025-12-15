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

    //Este malparidito es como arriva para ve el top pero sin sacarlo de la pila

    public T peek(){
        if (isEmpty()){
            return null;
        }
        return (T) array[top];
    }


    //Checo si la pila esta vacia
    public boolean isEmpty() {
        return top == -1;//Si el tope es -1 significa que no hay elementos
    }
    //Checo el tamano actual de la pila
    public int size(){
        return top + 1; //Como el tope empieza en -1 le sumo 1 para obtener el tamano
    }
    //Ahora voy a aumentar el tamano del arreglo si se llena
    private void resize(){
        int newCapacity = capacity * 2; //Doble el tamano
        Object[] newArray = new Object[newCapacity];
        //Copio los elementos del arreglo viejo al nuevo
        for (int i = 0; i <= top; i++){
            newArray[i] = array[i];
        }
        array = newArray; //Apunto al nuevo arreglo
        capacity = newCapacity; //Actualizo la capacidad
    }

    //Este metodo es para obtener todos los elementos de la pila como un arreglo
    //lo agrego hasta ahora porque se me olvido me lleva el tren jajaj pero bueno
    //ya esta aqui me di cuenta hasta que estaba haciendo el otro servicio
    public Object[] toArray(){
        Object[] result = new Object[top + 1]; //Creo un arreglo del tamano actual de la pila
        for (int i = 0; i <= top; i++){
            result[i] = array[i]; //Copio cada elemento
        }
        return result;
    }

}
