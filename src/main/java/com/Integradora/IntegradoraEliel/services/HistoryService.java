package com.Integradora.IntegradoraEliel.services;

import com.Integradora.IntegradoraEliel.datastructures.ArrayStack;
import com.Integradora.IntegradoraEliel.models.HistoryAction;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HistoryService {
    private final Object object;
    private ArrayStack<HistoryAction> historyStack = new ArrayStack<>();

    public HistoryService(@Qualifier("mbeanExporter") Object object) {
        this.object = object;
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
    //Obtengo todito el historial como una pila de accciones
    public List<HistoryAction> getAll(){
        List<HistoryAction> result = new ArrayList<>();
        Object[] array = historyStack.toArray();
        for (int  i = array.length - 1; i>=0; i--){
            result.add((HistoryAction) array[i]);
        }
        return result;
    }

    //Verifico si el historial esta vacio
    public boolean isEmpty(){
        return historyStack.isEmpty();
    }


}
