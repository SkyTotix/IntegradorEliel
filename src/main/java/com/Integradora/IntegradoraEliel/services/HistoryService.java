package com.Integradora.IntegradoraEliel.services;

import com.Integradora.IntegradoraEliel.datastructures.ArrayStack;
import com.Integradora.IntegradoraEliel.models.HistoryAction;
import org.springframework.stereotype.Service;

@Service
public class HistoryService {
    private ArrayStack<HistoryAction> historyStack = new ArrayStack<>();

    public HistoryService() {
    }


    //Voy agregar una accion al historial
    public void addAction(HistoryAction action){
        historyStack.push(action);

    }

    //Aqui voy a obtener la ultima accion pero sin sacarla de la pila
    public HistoryAction peekLast(){
        return historyStack.peek();
    }
    //Aqui esta lo bueno saco la ultima accion de la pila para deshacerla
    public HistoryAction undo(){
        return historyStack.pop();
    }
    //Obtengo todito el historial como arreglo de acciones
    public Object[] getAll(){
        return historyStack.toArray();
    }

    //Verifico si el historial esta vacio
    public boolean isEmpty(){
        return historyStack.isEmpty();
    }


}
